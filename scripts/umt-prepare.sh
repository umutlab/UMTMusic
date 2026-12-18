#!/usr/bin/env bash
set -eu
file=core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/Ytmusic.kt
sed -i 's|api.github.com/repos/maxrave-dev/SimpMusic/releases/latest|api.github.com/repos/umutlab/UMTMusic/releases/latest|g' "$file"
grep -q 'api.github.com/repos/umutlab/UMTMusic/releases/latest' "$file"
