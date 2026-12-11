package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;

public class ExitCommand implements Command {
    @Override
    public String getKey() {
        return "exit";
    }

    @Override
    public CommandResult execute(String[] args) {
        System.out.println("До свидания!");
        return CommandResult.EXIT;
    }

    @Override
    public String description() {
        return "выход";
    }
}
