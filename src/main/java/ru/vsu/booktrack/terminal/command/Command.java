package ru.vsu.booktrack.terminal.command;

public interface Command {
    CommandResult execute(String[] args);

    String description();

    String getKey();
}
