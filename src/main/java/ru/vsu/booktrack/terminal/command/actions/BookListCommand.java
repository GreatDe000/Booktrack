package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;
import ru.vsu.booktrack.terminal.format.BookFormatter;

import java.util.List;

public class BookListCommand implements Command {
    private final LibraryService service;

    public BookListCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book list";
    }

    @Override
    public CommandResult execute(String[] args) {
        List<Book> books = service.getAllBooks();
        BookFormatter.printBooks(books, "Библиотека пуста.");
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "список всех книг";
    }
}
