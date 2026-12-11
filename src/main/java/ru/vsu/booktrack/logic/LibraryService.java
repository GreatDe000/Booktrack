package ru.vsu.booktrack.logic;

import ru.vsu.booktrack.domain.Book;

import java.util.List;
import java.util.UUID;

public interface LibraryService {
    Book addBook(String title, String author, int readingIntervalDays);

    Book getBookById(UUID id);

    List<Book> getAllBooks();

    void deleteBook(UUID id);

    Book markAsRead(UUID id);

    List<Book> findDueForReading();

    Book getBookByTitle(String title);
}
