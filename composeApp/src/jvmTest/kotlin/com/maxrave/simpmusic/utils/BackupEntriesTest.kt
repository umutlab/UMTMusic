package com.maxrave.simpmusic.utils

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BackupEntriesTest {
    @Test
    fun acceptsTheNamesABackupHolds() {
        listOf("settings.preferences_pb", "Music Database", "download/12/3.0.1700000000.v3.exo", "download/a..b")
            .forEach { assertTrue(isSafeBackupEntry(it), it) }
    }

    @Test
    fun refusesNamesThatLeaveTheirFolder() {
        listOf("", "/etc/hosts", "../datastore/x", "download/../../databases/x", "download/..", "download\\..\\x")
            .forEach { assertFalse(isSafeBackupEntry(it), it) }
    }
}
