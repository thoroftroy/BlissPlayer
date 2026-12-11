package com.blissplayer.music.playback

/** Platform-independent output snapshot, shared by the Android adapter and tests. */
data class AudioOutput(val id: String, val name: String, val wireless: Boolean = false)

object OutputRouting {
    const val SPEAKER = "Phone speaker / wired" // keep existing speaker presets
    val speaker = AudioOutput("speaker", SPEAKER)

    fun select(available: List<AudioOutput>, routed: List<AudioOutput>?): AudioOutput {
        // Never trust a cached route to a device which no longer exists.
        if (routed != null) {
            return routed.firstNotNullOfOrNull { route -> available.find { it.id == route.id } }
                ?: speaker
        }
        // Older Android versions cannot query the selected media route.
        return available.firstOrNull { it.wireless }
            ?: available.firstOrNull { it.id != speaker.id }
            ?: speaker
    }
}

/** Switching never copies the car's boost over an already remembered speaker. */
internal class OutputPresetMemory(
    private val read: (String) -> Float?,
    private val write: (String, Float) -> Unit,
    initialBoost: Float
) {
    var device = OutputRouting.SPEAKER
        private set
    var boost = initialBoost.coerceIn(0.01f, 20f)
        private set

    init {
        // A new install must have a safe fallback even if the first route is a car.
        if (read(device) == null) write(device, 1f)
    }

    fun select(name: String, restore: Boolean): Boolean {
        if (name == device) return false
        write(device, boost)
        device = name
        val remembered = read(name)
        if (restore && remembered != null) boost = remembered.coerceIn(0.01f, 20f)
        write(name, boost) // new output automatically inherits the current setting
        return true
    }

    fun setBoost(value: Float) {
        boost = if (value.isFinite()) value.coerceIn(0.01f, 20f) else 1f
        write(device, boost)
    }
}

/**
 * Decides when a wireless output counts as freshly connected, for per-device autoplay. While a Bluetooth speaker
 * disconnects, Android can report it routed again for a moment (the device list and the media route update out
 * of step), which used to look like a new connection and started the music right as the speaker went away.
 * Only a device that was absent from the previous snapshot, that did not leave in the last [rejoinMs], and that
 * appears outside [quietMs] of a disconnect or "becoming noisy" signal is a candidate; the caller then confirms it
 * is still there after a short wait before playing.
 */
internal class AutoplayGate(private val rejoinMs: Long = 10_000, private val quietMs: Long = 5_000) {
    private var previous: Set<String>? = null
    private val goneAt = mutableMapOf<String, Long>()
    private var disconnectAt = Long.MIN_VALUE / 2

    fun onDisconnectSignal(now: Long) { disconnectAt = now }

    /** Feed every snapshot of the wireless outputs present; returns the ones that just connected. */
    fun onSnapshot(wireless: Set<String>, now: Long): Set<String> {
        val before = previous
        previous = wireless
        if (before == null) return emptySet() // what is already connected when we start is not a new connection
        (before - wireless).forEach { goneAt[it] = now }
        if (now - disconnectAt < quietMs) return emptySet()
        return (wireless - before).filterTo(mutableSetOf()) { name -> goneAt[name]?.let { now - it >= rejoinMs } ?: true }
    }
}
