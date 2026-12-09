package com.bennybar.luli_for_reddit.feature.media

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UnmuteHintTest {
    /** Settings › Open videos muted: a muted clip with sound offers it. */
    @Test
    fun aMutedClipWithSoundOffersIt() {
        assertTrue(offersUnmute(muted = true, gif = false, hasAudio = true))
    }

    /** With sound already on there's nothing to offer. */
    @Test
    fun anUnmutedClipDoesNot() {
        assertFalse(offersUnmute(muted = false, gif = false, hasAudio = true))
    }

    /** A GIF, or a clip without an audio track, has no sound to give. */
    @Test
    fun silentClipsDoNot() {
        assertFalse(offersUnmute(muted = true, gif = true, hasAudio = true))
        assertFalse(offersUnmute(muted = true, gif = false, hasAudio = false))
    }
}
