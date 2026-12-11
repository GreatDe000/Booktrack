package ru.vsu.booktrack.domain.error;

public class EntityNotFoundException extends AppException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
