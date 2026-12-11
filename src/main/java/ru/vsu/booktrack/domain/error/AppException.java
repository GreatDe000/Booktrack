package ru.vsu.booktrack.domain.error;

public class AppException extends RuntimeException {
    public AppException(String message) {
        super(message);
    }
}
