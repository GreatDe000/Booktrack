package ru.vsu.booktrack.catalog;

import ru.vsu.booktrack.domain.Book;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookCatalog extends Catalog<Book, UUID> {
    List<Book> findDueForReading(LocalDate today);

    List<Book> findByTitle(String title);
}
