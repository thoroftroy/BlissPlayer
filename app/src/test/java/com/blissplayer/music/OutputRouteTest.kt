package com.blissplayer.music

import android.media.AudioDeviceInfo
import com.blissplayer.music.playback.OutputRoute
import org.junit.Assert.*
import org.junit.Test

class OutputRouteTest {
    private val car = OutputRoute.key(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, "AA", "Car")!!
    private val buds = OutputRoute.key(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, "BB", "Skullcandy")!!

    @Test fun carGoneWhileEarbudsStayConnectedPauses() {
        val r = OutputRoute(); r.playing(setOf(car), 0)
        assertTrue(r.lost(setOf(car), 60_000))
        assertFalse(r.lost(setOf(car), 60_001))   // once
    }
    @Test fun soundMovedJustBeforeTheNewsStillPauses() {
        val r = OutputRoute(); r.playing(setOf(car), 0); r.playing(setOf(buds), 60_000)
        assertTrue(r.lost(setOf(car), 60_500))
    }
    @Test fun losingAnOutputThatIsNotPlayingDoesNothing() {
        val r = OutputRoute(); r.playing(setOf(car), 0); r.playing(setOf(buds), 60_000)
        assertFalse(r.lost(setOf(car), 90_000))
        assertTrue(r.lost(setOf(buds), 90_001))
    }
    @Test fun callSideAndSpeakerDoNotCount() {
        assertNull(OutputRoute.key(AudioDeviceInfo.TYPE_BLUETOOTH_SCO, "AA", "Car"))
        assertNull(OutputRoute.key(AudioDeviceInfo.TYPE_BUILTIN_SPEAKER, "", "Phone"))
    }
}
