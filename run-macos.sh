#!/bin/bash
# BookTrack launcher for macOS Terminal / Finder.
cd "$(dirname "$0")" || exit 1

printf '\nBookTrack — запуск приложения для macOS\n\n'

if ! command -v java >/dev/null 2>&1; then
    echo "Не найдена Java. Установите JDK 17 или новее и повторите запуск."
    read -r -p "Нажмите Enter, чтобы закрыть окно..." _
    exit 1
fi

JAVA_VERSION="$(java -version 2>&1 | awk -F '"' '/version/ { print $2; exit }')"
JAVA_MAJOR="${JAVA_VERSION%%.*}"
echo "Обнаружена Java: ${JAVA_VERSION:-не удалось определить версию}"

if [[ -z "$JAVA_MAJOR" || ! "$JAVA_MAJOR" =~ ^[0-9]+$ || "$JAVA_MAJOR" -lt 17 ]]; then
    echo "Для запуска требуется JDK 17 или новее."
    read -r -p "Нажмите Enter, чтобы закрыть окно..." _
    exit 1
fi

# Java 24+ warns when Gradle's native platform library uses JNI without this option.
if [[ "$JAVA_MAJOR" -ge 24 ]]; then
    export JAVA_TOOL_OPTIONS="${JAVA_TOOL_OPTIONS:+$JAVA_TOOL_OPTIONS }--enable-native-access=ALL-UNNAMED"
fi

chmod +x ./gradlew
./gradlew run
status=$?

if [ "$status" -eq 0 ]; then
    printf '\nРабота BookTrack завершена.\n'
else
    printf '\nНе удалось запустить BookTrack. Текст ошибки Gradle находится выше. При первом запуске требуется интернет для загрузки Gradle и зависимостей.\n'
fi

read -r -p "Нажмите Enter, чтобы закрыть окно..." _
exit "$status"
