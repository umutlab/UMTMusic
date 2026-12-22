package com.maxrave.simpmusic.utils

import com.eygraber.uri.Uri
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class YouTubeLinksTest {
    private fun idOf(link: String) = videoIdOf(Uri.parse(link))

    @Test
    fun readsEveryVideoLinkTheManifestClaims() {
        listOf(
            "https://music.youtube.com/watch?v=dQw4w9WgXcQ&si=abc",
            "https://www.youtube.com/watch?list=PL123&v=dQw4w9WgXcQ",
            "https://youtu.be/dQw4w9WgXcQ?t=42",
            "https://www.youtube.com/v/dQw4w9WgXcQ",
            "https://www.youtube.com/embed/dQw4w9WgXcQ?autoplay=1",
            "https://www.youtube.com/shorts/dQw4w9WgXcQ",
            "https://www.youtube.com/live/dQw4w9WgXcQ",
            "vnd.youtube:dQw4w9WgXcQ",
            "vnd.youtube:dQw4w9WgXcQ?t=5",
            "vnd.youtube://dQw4w9WgXcQ",
        ).forEach { assertEquals("dQw4w9WgXcQ", idOf(it), it) }
    }

    @Test
    fun refusesWhatNamesNoVideo() {
        listOf(
            "https://www.youtube.com/",
            "https://www.youtube.com/watch",
            "https://www.youtube.com/embed/",
            "https://www.youtube.com/user/someone",
            "https://youtu.be/",
            "https://youtu.be/too-short",
            "vnd.youtube:",
            "just some shared text",
        ).forEach { assertNull(idOf(it), it) }
    }
}
