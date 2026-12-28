#!/usr/bin/env bash
# Builds dist/UMTMusic-<version>-ios-unsigned.ipa on a Mac with Xcode and JDK 21. Used by GitHub Actions and Codemagic.
set -euo pipefail
cd "$(dirname "$0")/.."
touch local.properties
bash scripts/umt-prepare.sh

# CI Macs have 7-8 GB: with the release cache the framework links at about 2.4 GB of heap.
python3 scripts/build-ios-framework.py :iosFramework:linkReleaseFrameworkIosArm64 \
  --max-workers=2 "-Dorg.gradle.jvmargs=-Xmx4g -XX:+UseParallelGC"

xcodebuild archive \
  -project iosApp/SimpMusic.xcodeproj -scheme SimpMusic -configuration Release \
  -destination 'generic/platform=iOS' -archivePath build/ios/UMTMusic.xcarchive \
  CODE_SIGNING_ALLOWED=NO SKIP_KOTLIN_BUILD=YES

app=build/ios/UMTMusic.xcarchive/Products/Applications/SimpMusic.app
test "$(/usr/libexec/PlistBuddy -c 'Print :CFBundleIdentifier' "$app/Info.plist")" = com.umutlab.umtmusic
version=$(/usr/libexec/PlistBuddy -c 'Print :CFBundleShortVersionString' "$app/Info.plist")
test -d "$app/compose-resources/composeResources"
mkdir -p build/ios/Payload dist
cp -R "$app" build/ios/Payload/
signed=build/ios/Payload/SimpMusic.app
# Ad-hoc signature with empty entitlements: no certificate, but signing tools that merge a
# profile's entitlements expect the binary to carry some already.
plutil -create xml1 build/ios/empty.entitlements
for fw in "$signed"/Frameworks/*.framework; do
  [ -d "$fw" ] || continue
  codesign --force --sign - "$fw"
done
codesign --force --sign - --entitlements build/ios/empty.entitlements "$signed"
codesign --verify --deep --strict "$signed"
name="UMTMusic-$version-ios-unsigned.ipa"
(cd build/ios && zip -qry "../../dist/$name" Payload)
unzip -tq "dist/$name"
(cd dist && shasum -a 256 "$name" | tee "$name.sha256")
