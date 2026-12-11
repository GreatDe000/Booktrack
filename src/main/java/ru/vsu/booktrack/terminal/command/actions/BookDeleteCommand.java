package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;

public class BookDeleteCommand implements Command {
    private final LibraryService service;

    public BookDeleteCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book delete";
    }

    @Override
    public CommandResult execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите название: book delete \"Название\"");
            return CommandResult.CONTINUE;
        }
        Book book = service.getBookByTitle(args[0]);
        service.deleteBook(book.getId());
        System.out.println("Книга удалена.");
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "удалить книгу: book delete \"Название\"";
    }
}
