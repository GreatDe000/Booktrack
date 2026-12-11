package ru.vsu.booktrack.common;

public class TextUtils {
    private TextUtils() {
    }

    public static boolean isNullOrBlank(String value) {
        return value == null || value.isBlank();
    }
}
