package com.michaeleisemann.fosh;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public enum SlashCommand {
    HELP ("Show commands","/help", "/help", "/?"),
    MODEL ("Pick a model", "/model [" + Arrays.stream(Model.values()).map(m -> m.name().toLowerCase()).collect(Collectors.joining(", ")) + "]",  "/model"),
    QUIT ("Quit the program", "/quit", "/quit", "/exit", "/q"),
    CLEAR_HISTORY ("Clear conversation history", "/clear", "/clear", "/clear-history"),
    ;

    private final String description;
    private final String usage;
    private final List<String> names;

    SlashCommand(String description, String usage, String... names) {
        this.description = description;
        this.usage = usage;
        this.names = List.of(names);
    }

    public static Optional<SlashCommand> fromInput(String userSlashCommand) {
        for (SlashCommand sc : SlashCommand.values()) {
            for (String scName : sc.getNames()) {
                if (userSlashCommand.equalsIgnoreCase(scName)) {
                    return Optional.of(sc);
                }
            }
        }
        return Optional.empty();
    }

    public String getDescription() {
        return description;
    }

    public List<String> getNames() {
        return names;
    }

    public static String helpString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s%-40s%s%n", "Command","Description", "Usage"));
        sb.append("-".repeat(60) + System.lineSeparator());
        for (SlashCommand sc : SlashCommand.values()) {
            sb.append(String.format("%-10s ", sc.names.get(0)));
            sb.append(String.format("%-40s ", sc.description));
            sb.append(sc.usage + System.lineSeparator());
        }
        return sb.toString();
    }
}
