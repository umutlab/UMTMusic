package com.maxrave.simpmusic.extension

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProxyValidationTest {
    @Test
    fun acceptsHostsWithoutPorts() {
        for (host in listOf("localhost", "my-proxy.example", "10.0.0.1", "::1", "fe80::1", "2001:db8:0:1:2:3:4:5", "::ffff:192.0.2.1")) {
            assertTrue(isValidProxyHost(host), host)
        }
    }

    @Test
    fun rejectsMalformedAddressesAndLabels() {
        for (host in listOf("", "256.1.2.3", "1.2.3", "a.-b", "a-.b", "a..b", "a".repeat(64), ":", "1:2", "1::2::3", ":::1", "a:8080", "1::ffff:300.1.2.3")) {
            assertFalse(isValidProxyHost(host), host)
        }
    }

    @Test
    fun portsAreBounded() {
        for (port in listOf(-1, 0, 65536, Int.MAX_VALUE)) assertFalse(isValidProxyPort(port))
        for (port in listOf(1, 8080, 65535)) assertTrue(isValidProxyPort(port))
    }
}
