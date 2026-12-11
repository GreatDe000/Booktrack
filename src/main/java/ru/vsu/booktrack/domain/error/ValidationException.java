package ru.vsu.booktrack.domain.error;

public class ValidationException extends AppException {
    public ValidationException(String message) {
        super(message);
    }
}
