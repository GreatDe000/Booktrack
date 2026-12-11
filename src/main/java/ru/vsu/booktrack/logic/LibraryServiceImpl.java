package ru.vsu.booktrack.logic;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.domain.error.EntityNotFoundException;
import ru.vsu.booktrack.domain.error.ValidationException;
import ru.vsu.booktrack.catalog.BookCatalog;
import ru.vsu.booktrack.common.TextUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class LibraryServiceImpl implements LibraryService {
    private final BookCatalog repository;

    public LibraryServiceImpl(BookCatalog repository) {
        if (repository == null) {
            throw new ValidationException("Репозиторий не может быть null");
        }
        this.repository = repository;
    }

    @Override
    public Book addBook(String title, String author, int readingIntervalDays) {
        if (TextUtils.isNullOrBlank(title)) {
            throw new ValidationException("Название не может быть пустым");
        }
        if (TextUtils.isNullOrBlank(author)) {
            throw new ValidationException("Автор не может быть пустым");
        }
        if (readingIntervalDays <= 0) {
            throw new ValidationException("Интервал чтения должен быть больше нуля");
        }

        List<Book> existing = repository.findByTitle(title);
        if (!existing.isEmpty()) {
            throw new ValidationException("Книга с названием '" + title + "' уже существует. Укажите другое название.");
        }

        Book book = new Book(title, author, readingIntervalDays);
        repository.save(book);
        return book;
    }

    @Override
    public Book getBookById(UUID id) {
        if (id == null) {
            throw new ValidationException("Id не может быть null");
        }
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Книга с id " + id + " не найдена"));
    }

    @Override
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @Override
    public void deleteBook(UUID id) {
        if (id == null) {
            throw new ValidationException("Id не может быть null");
        }
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Книга с id " + id + " не найдена");
        }
        repository.deleteById(id);
    }

    @Override
    public Book markAsRead(UUID id) {
        Book book = getBookById(id);
        book.setLastRead(LocalDate.now());
        repository.save(book);
        return book;
    }

    @Override
    public List<Book> findDueForReading() {
        return repository.findDueForReading(LocalDate.now());
    }

    @Override
    public Book getBookByTitle(String title) {
        if (TextUtils.isNullOrBlank(title)) {
            throw new ValidationException("Название не может быть пустым");
        }
        List<Book> found = repository.findByTitle(title);
        if (found.isEmpty()) {
            throw new EntityNotFoundException("Книга с названием '" + title + "' не найдена");
        }
        return found.get(0);
    }
}
