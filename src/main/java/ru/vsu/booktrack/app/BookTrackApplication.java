package ru.vsu.booktrack.app;

import ru.vsu.booktrack.catalog.BookCatalog;
import ru.vsu.booktrack.catalog.InMemoryBookCatalog;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.logic.LibraryServiceImpl;
import ru.vsu.booktrack.terminal.ConsoleUI;

public class BookTrackApplication {
    public static void main(String[] args) {
        BookCatalog repository = new InMemoryBookCatalog();
        LibraryService service = new LibraryServiceImpl(repository);
        ConsoleUI ui = new ConsoleUI(service);
        ui.start();
    }
}
