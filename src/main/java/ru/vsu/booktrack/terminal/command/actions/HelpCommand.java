package ru.vsu.booktrack.terminal.command.actions;

import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;

import java.util.Map;
import java.util.TreeMap;

public class HelpCommand implements Command {
    private final Map<String, Command> commands;

    public HelpCommand(Map<String, Command> commands) {
        this.commands = commands;
    }

    @Override
    public String getKey() {
        return "help";
    }

    @Override
    public CommandResult execute(String[] args) {
        System.out.println("Доступные команды:");
        for (Map.Entry<String, Command> entry : new TreeMap<>(commands).entrySet()) {
            System.out.printf("  %-18s — %s%n", entry.getKey(), entry.getValue().description());
        }
        return CommandResult.CONTINUE;
    }

    @Override
    public String description() {
        return "показать список команд";
    }
}
