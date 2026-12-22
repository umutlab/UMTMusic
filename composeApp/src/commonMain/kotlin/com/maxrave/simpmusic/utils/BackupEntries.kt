package com.maxrave.simpmusic.utils

/**
 * Whether a zip entry's name stays inside the folder it is restored into. A backup can come from
 * anywhere, and a name with a ".." part would otherwise write over any file the app owns.
 */
internal fun isSafeBackupEntry(name: String): Boolean =
    name.isNotEmpty() &&
        !name.startsWith("/") &&
        '\\' !in name &&
        name.split('/').none { it == ".." }
