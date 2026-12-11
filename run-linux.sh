#!/bin/sh
# BookTrack launcher for Linux.
cd "$(dirname "$0")" || exit 1

if ! java -version >/dev/null 2>&1; then
    echo "Не найдена Java. Установите JDK 17 или новее."
    exit 1
fi

chmod +x ./gradlew
exec ./gradlew run
