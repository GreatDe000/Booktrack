package ru.vsu.booktrack.domain;

import ru.vsu.booktrack.domain.error.ValidationException;
import ru.vsu.booktrack.common.TextUtils;

import java.time.LocalDate;
import java.util.UUID;

public class Book extends AbstractEntity<UUID> {
    private String title;
    private String author;
    private LocalDate lastRead;
    private int readingIntervalDays;

    public Book(UUID id, String title, String author, LocalDate lastRead, int readingIntervalDays) {
        super(id);
        validate(title, author, readingIntervalDays);
        this.title = title.trim();
        this.author = author.trim();
        this.lastRead = lastRead;
        this.readingIntervalDays = readingIntervalDays;
    }

    public Book(String title, String author, int readingIntervalDays) {
        this(UUID.randomUUID(), title, author, null, readingIntervalDays);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getLastRead() {
        return lastRead;
    }

    public int getReadingIntervalDays() {
        return readingIntervalDays;
    }

    public void setLastRead(LocalDate lastRead) {
        this.lastRead = lastRead;
    }

    private static void validate(String title, String author, int readingIntervalDays) {
        if (TextUtils.isNullOrBlank(title)) {
            throw new ValidationException("Название книги не может быть пустым");
        }
        if (TextUtils.isNullOrBlank(author)) {
            throw new ValidationException("Автор книги не может быть пустым");
        }
        if (readingIntervalDays <= 0) {
            throw new ValidationException("Интервал чтения должен быть больше нуля");
        }
    }
}
