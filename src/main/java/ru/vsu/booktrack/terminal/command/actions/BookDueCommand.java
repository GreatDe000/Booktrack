package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;
import ru.vsu.booktrack.terminal.format.BookFormatter;

import java.util.List;

public class BookDueCommand implements Command {
    private final LibraryService service;

    public BookDueCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book due";
    }

    @Override
    public CommandResult execute(String[] args) {
        List<Book> books = service.findDueForReading();
        BookFormatter.printBooks(books, "Сейчас нет книг, которые пора читать.");
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "показать книги, которые пора продолжить читать";
    }
}
