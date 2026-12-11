package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;

public class BookReadCommand implements Command {
    private final LibraryService service;

    public BookReadCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book read";
    }

    @Override
    public CommandResult execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите название: book read \"Название\"");
            return CommandResult.CONTINUE;
        }
        Book book = service.getBookByTitle(args[0]);
        Book readBook = service.markAsRead(book.getId());
        System.out.println("Чтение отмечено: " + readBook.getTitle()
                + " (дата: " + readBook.getLastRead() + ")");
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "отметить чтение книги: book read \"Название\"";
    }
}
