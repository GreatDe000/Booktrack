package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;
import ru.vsu.booktrack.terminal.format.BookFormatter;

public class BookGetCommand implements Command {
    private final LibraryService service;

    public BookGetCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book get";
    }

    @Override
    public CommandResult execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите название: book get \"Название\"");
            return CommandResult.CONTINUE;
        }
        Book book = service.getBookByTitle(args[0]);
        BookFormatter.printBook(book);
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "показать книгу: book get \"Название\"";
    }
}
