package com.blissplayer.music.playback

import android.media.AudioDeviceInfo

/** Remembers which detachable output (Bluetooth, wired, USB) the music is going to, and tells when that one is taken away. */
class OutputRoute {
    private var now: Set<String> = emptySet()
    private var before: Set<String> = emptySet()
    private var changedAt = 0L

    /** Sound is going to [outputs] at [at] (ms). An empty set means the phone's speaker, or an Android too old to ask. */
    fun playing(outputs: Set<String>, at: Long = System.currentTimeMillis()) {
        if (outputs == now) return
        before = now; now = outputs; changedAt = at
    }

    /** True when something among [gone] is what the music was playing through. */
    fun lost(gone: Set<String>, at: Long = System.currentTimeMillis()): Boolean {
        // Android can move the sound a moment before it says the old output is gone.
        val hit = now.any { it in gone } || at - changedAt < 3000 && before.any { it in gone }
        if (hit) { now = emptySet(); before = emptySet() }
        return hit
    }

    companion object {
        private val DETACHABLE = setOf(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, AudioDeviceInfo.TYPE_WIRED_HEADSET, AudioDeviceInfo.TYPE_WIRED_HEADPHONES, AudioDeviceInfo.TYPE_USB_HEADSET,
            AudioDeviceInfo.TYPE_USB_DEVICE, AudioDeviceInfo.TYPE_LINE_ANALOG, AudioDeviceInfo.TYPE_DOCK, AudioDeviceInfo.TYPE_HEARING_AID, AudioDeviceInfo.TYPE_BLE_HEADSET, AudioDeviceInfo.TYPE_BLE_SPEAKER)

        /** The call side of a headset (SCO) comes and goes while its music side stays, so it doesn't count. */
        fun key(type: Int, address: String, name: String): String? = if (type in DETACHABLE) "$type|" + address.ifBlank { name } else null
    }
}
