package com.maxrave.simpmusic.extension

internal fun isValidProxyHost(host: String): Boolean {
    if (host.isEmpty() || host.length > 253) return false
    if (':' in host) return isIpv6Literal(host)
    if (host.all { it in '0'..'9' || it == '.' }) return isIpv4Literal(host)
    return host.split('.').all { label ->
        label.length in 1..63 && label.first() != '-' && label.last() != '-' &&
            label.all { it in 'a'..'z' || it in 'A'..'Z' || it in '0'..'9' || it == '-' }
    }
}

private fun isIpv4Literal(host: String): Boolean {
    val parts = host.split('.')
    return parts.size == 4 && parts.all { part ->
        part.length in 1..3 && part.all { it in '0'..'9' } && part.toInt() <= 255
    }
}

private fun isIpv6Literal(host: String): Boolean {
    val halves = host.split("::")
    if (halves.size > 2) return false
    val groups = halves.filter { it.isNotEmpty() }.flatMap { it.split(':') }
    var count = 0
    for ((index, group) in groups.withIndex()) {
        if ('.' in group) {
            if (index != groups.lastIndex || !host.endsWith(group) || !isIpv4Literal(group)) return false
            count += 2
        } else {
            if (group.length !in 1..4 || group.any { it !in "0123456789abcdefABCDEF" }) return false
            count++
        }
    }
    return if (halves.size == 2) count < 8 else count == 8
}

internal fun isValidProxyPort(port: Int): Boolean = port in 1..65535
