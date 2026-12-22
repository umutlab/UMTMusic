package com.maxrave.simpmusic.utils

import com.eygraber.uri.Uri

private val VIDEO_ID = Regex("[A-Za-z0-9_-]{11}")

/** The video a YouTube link opens, in every form the Android manifest claims, or null. */
internal fun videoIdOf(link: Uri): String? {
    val segments = link.pathSegments
    val id =
        when {
            // vnd.youtube:VIDEO_ID, which has no path at all, and vnd.youtube://VIDEO_ID
            link.scheme?.startsWith("vnd.youtube") == true ->
                link.schemeSpecificPart
                    ?.removePrefix("//")
                    ?.substringBefore('?')
                    ?.substringBefore('/')
            link.host == "youtu.be" -> segments.firstOrNull()
            segments.firstOrNull() == "watch" -> link.getQueryParameter("v")
            segments.firstOrNull() in setOf("v", "embed", "shorts", "live") -> segments.getOrNull(1)
            else -> null
        }
    return id?.takeIf { VIDEO_ID.matches(it) }
}
