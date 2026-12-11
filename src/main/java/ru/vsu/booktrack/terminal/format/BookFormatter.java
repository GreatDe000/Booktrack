package ru.vsu.booktrack.terminal.format;

import ru.vsu.booktrack.domain.Book;

import java.util.List;

public class BookFormatter {
    private static final int WIDTH = 88;
    public static final String SEPARATOR = "-".repeat(WIDTH);

    public static void printBooks(List<Book> books, String emptyMessage) {
        if (books.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        System.out.printf("%-4s %-30s %-24s %-16s %s%n",
                "№", "Название", "Автор", "Последнее чтение", "Интервал");
        System.out.println(SEPARATOR);
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            String lastRead = book.getLastRead() == null
                    ? "не читали" : book.getLastRead().toString();
            System.out.printf("%-4d %-30s %-24s %-16s %d дн.%n",
                    i + 1, book.getTitle(), book.getAuthor(), lastRead,
                    book.getReadingIntervalDays());
        }
    }

    public static void printBook(Book book) {
        System.out.println("Id:                  " + book.getId());
        System.out.println("Название:            " + book.getTitle());
        System.out.println("Автор:               " + book.getAuthor());
        System.out.println("Последнее чтение:    "
                + (book.getLastRead() == null ? "ещё не читали" : book.getLastRead()));
        System.out.println("Интервал чтения:     " + book.getReadingIntervalDays() + " дн.");
    }
}
