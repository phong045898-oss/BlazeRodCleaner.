#!/usr/bin/env sh
set -eu
if ! command -v gradle >/dev/null 2>&1; then
  echo "ERROR: Gradle 9.2 or newer is required." >&2
  exit 1
fi
gradle build
echo "Build complete: build/libs/blaze-rod-cleaner-1.0.0.jar"
