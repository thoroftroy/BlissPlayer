package com.blissplayer.music

import com.blissplayer.music.playback.AutoplayGate
import org.junit.Assert.assertEquals
import org.junit.Test

class AutoplayGateTest {
    private val spk = "BT: JBL Flip"

    @Test fun already_connected_at_start_is_not_a_connection() {
        val g = AutoplayGate()
        assertEquals(emptySet<String>(), g.onSnapshot(setOf(spk), 0))
    }

    @Test fun real_connection_is_reported_once() {
        val g = AutoplayGate()
        g.onSnapshot(emptySet(), 0)
        assertEquals(setOf(spk), g.onSnapshot(setOf(spk), 60_000))
        assertEquals(emptySet<String>(), g.onSnapshot(setOf(spk), 61_000))
    }

    @Test fun flicker_while_disconnecting_never_counts() {
        // 12-05 report: the speaker vanished, came back in the device list for a moment, then left for good.
        val g = AutoplayGate()
        g.onSnapshot(setOf(spk), 0)
        g.onDisconnectSignal(100_000)
        assertEquals(emptySet<String>(), g.onSnapshot(emptySet(), 100_050))
        assertEquals(emptySet<String>(), g.onSnapshot(setOf(spk), 100_600))
        assertEquals(emptySet<String>(), g.onSnapshot(emptySet(), 101_200))
    }

    @Test fun flicker_without_any_broadcast_is_still_ignored() {
        val g = AutoplayGate()
        g.onSnapshot(setOf(spk), 0)
        g.onSnapshot(emptySet(), 50_000)
        assertEquals(emptySet<String>(), g.onSnapshot(setOf(spk), 52_000))
    }

    @Test fun reconnecting_later_plays_again() {
        val g = AutoplayGate()
        g.onSnapshot(setOf(spk), 0)
        g.onDisconnectSignal(10_000); g.onSnapshot(emptySet(), 10_000)
        assertEquals(setOf(spk), g.onSnapshot(setOf(spk), 40_000))
    }
}
