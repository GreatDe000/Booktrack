#!/bin/bash
# BookTrack launcher for macOS Finder.
cd "$(dirname "$0")" || exit 1
chmod +x ./gradlew ./run-macos.sh 2>/dev/null || true
exec ./run-macos.sh
