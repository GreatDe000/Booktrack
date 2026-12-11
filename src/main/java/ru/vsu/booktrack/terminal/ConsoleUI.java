package ru.vsu.booktrack.terminal;

import ru.vsu.booktrack.domain.error.AppException;
import ru.vsu.booktrack.logic.LibraryService;
import ru.vsu.booktrack.terminal.command.Command;
import ru.vsu.booktrack.terminal.command.CommandResult;
import ru.vsu.booktrack.terminal.command.ConsoleHelper;
import ru.vsu.booktrack.terminal.command.actions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final ConsoleHelper helper;
    private final Map<String, Command> commands = new HashMap<>();

    public ConsoleUI(LibraryService service) {
        this.helper = new ConsoleHelper(new Scanner(System.in));

        List<Command> allCommands = List.of(
                new BookAddCommand(service),
                new BookListCommand(service),
                new BookGetCommand(service),
                new BookDeleteCommand(service),
                new BookReadCommand(service),
                new BookDueCommand(service),
                new ExitCommand()
        );

        for (Command command : allCommands) {
            commands.put(command.getKey(), command);
        }

        Command help = new HelpCommand(commands);
        commands.put(help.getKey(), help);
    }

    public void start() {
        System.out.println("BookTrack — трекер чтения. Введите 'help' для списка команд.");
        boolean running = true;
        while (running) {
            String line = helper.readLine("> ");
            if (line.isBlank()) continue;

            List<String> tokensList = tokenize(line);
            if (tokensList.isEmpty()) continue;

            String matchedKey = null;
            for (String key : commands.keySet()) {
                int words = key.split(" ").length;
                if (tokensList.size() >= words) {
                    String prefix = String.join(" ", tokensList.subList(0, words));
                    if (prefix.equals(key)) {
                        matchedKey = key;
                        break;
                    }
                }
            }

            if (matchedKey == null) {
                System.out.println("Неизвестная команда. Введите 'help'.");
                continue;
            }

            int wordsInKey = matchedKey.split(" ").length;
            String[] args = tokensList.subList(wordsInKey, tokensList.size()).toArray(new String[0]);
            Command command = commands.get(matchedKey);
            try {
                if (command.execute(args) == CommandResult.EXIT) {
                    running = false;
                }
            } catch (AppException exception) {
                System.out.println("Ошибка: " + exception.getMessage());
            }
        }
    }

    private List<String> tokenize(String line) {
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (char character : line.toCharArray()) {
            if (character == '"') {
                inQuotes = !inQuotes;
            } else if (Character.isWhitespace(character) && !inQuotes) {
                if (current.length() > 0) {
                    tokens.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(character);
            }
        }
        if (current.length() > 0) {
            tokens.add(current.toString());
        }
        return tokens;
    }
}
