package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.domain.Book;
import ru.vsu.booktrack.domain.error.ValidationException;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;

public class BookAddCommand implements Command {
    private final LibraryService service;

    public BookAddCommand(LibraryService service) {
        this.service = service;
    }

    @Override
    public String getKey() {
        return "book add";
    }

    @Override
    public CommandResult execute(String[] args) {
        if (args.length < 3) {
            System.out.println("Формат: book add \"Название\" \"Автор\" <Интервал>");
            return CommandResult.CONTINUE;
        }
        if (!args[2].matches("\\d+")) {
            throw new ValidationException("Интервал должен быть положительным числом.");
        }

        int interval = Integer.parseInt(args[2]);
        Book book = service.addBook(args[0], args[1], interval);
        System.out.println("Книга добавлена: " + book.getTitle() + " (id: " + book.getId() + ")");
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "добавить книгу: book add \"Название\" \"Автор\" <Интервал>";
    }
}
