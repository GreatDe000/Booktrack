package ru.vsu.booktrack.catalog;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.domain.error.RepositoryException;
import ru.vsu.booktrack.common.TextUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryBookCatalog implements BookCatalog {
    private final Map<UUID, Book> storage = new HashMap<>();

    @Override
    public void save(Book book) {
        if (book == null) {
            throw new RepositoryException("Нельзя сохранить пустую книгу (null)");
        }
        storage.put(book.getId(), book);
    }

    @Override
    public void delete(Book book) {
        if (book == null) {
            throw new RepositoryException("Нельзя удалить пустую книгу (null)");
        }
        deleteById(book.getId());
    }

    @Override
    public void deleteById(UUID id) {
        if (id == null) {
            throw new RepositoryException("Id для удаления не может быть null");
        }
        storage.remove(id);
    }

    @Override
    public Optional<Book> findById(UUID id) {
        if (id == null) {
            throw new RepositoryException("Id для поиска не может быть null");
        }
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean existsById(UUID id) {
        if (id == null) {
            throw new RepositoryException("Id для проверки не может быть null");
        }
        return storage.containsKey(id);
    }

    @Override
    public List<Book> findDueForReading(LocalDate today) {
        if (today == null) {
            throw new RepositoryException("Дата не может быть null");
        }
        List<Book> result = new ArrayList<>();
        for (Book book : storage.values()) {
            if (isDueForReading(book, today)) {
                result.add(book);
            }
        }
        return result;
    }

    @Override
    public List<Book> findByTitle(String title) {
        if (TextUtils.isNullOrBlank(title)) {
            throw new RepositoryException("Название для поиска не может быть пустым");
        }
        List<Book> result = new ArrayList<>();
        for (Book book : storage.values()) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                result.add(book);
            }
        }
        return result;
    }

    private boolean isDueForReading(Book book, LocalDate today) {
        LocalDate lastRead = book.getLastRead();
        if (lastRead == null) {
            return true;
        }
        LocalDate nextReadingDate = lastRead.plusDays(book.getReadingIntervalDays());
        return !nextReadingDate.isAfter(today);
    }
}
