#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")/.."
patch=../scripts/umt-core.patch
if ! git -C core apply --reverse --check "$patch" 2>/dev/null; then
    git -C core apply --check "$patch"
    git -C core apply "$patch"
fi
file=core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/Ytmusic.kt
sed -i.bak 's|api.github.com/repos/maxrave-dev/SimpMusic/releases/latest|api.github.com/repos/umutlab/UMTMusic/releases/latest|g' "$file"
rm "$file.bak"
grep -q 'api.github.com/repos/umutlab/UMTMusic/releases/latest' "$file"
