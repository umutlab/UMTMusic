package com.maxrave.simpmusic.ui

import com.maxrave.simpmusic.ui.screen.library.LibraryDynamicPlaylistType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LibraryDynamicPlaylistTypeTest {
    @Test
    fun aLinkNamingNoListIsRefusedInsteadOfCrashing() {
        listOf("", "x", "recap_2026_13", "artist_liked_", "top_tracks_x_y", "favorite ")
            .forEach { assertNull(LibraryDynamicPlaylistType.toTypeOrNull(it), it) }
    }

    @Test
    fun knownListsReadBack() {
        listOf(
            LibraryDynamicPlaylistType.Favorite,
            LibraryDynamicPlaylistType.Downloaded,
            LibraryDynamicPlaylistType.ReplayMix,
            LibraryDynamicPlaylistType.ArtistLiked("UC_a-b"),
        ).forEach { assertEquals(it, LibraryDynamicPlaylistType.toTypeOrNull(it.toStringParams())) }
    }
}
