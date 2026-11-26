package com.michaeleisemann.fosh;

import jakarta.inject.Singleton;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Optional;


@Singleton
public class Repl {

    public int loop(Model model) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int exitCode = 0;
        while(true) {
            System.out.printf("(%s) > ", model.getSlug());
            System.out.flush();
            String userPrompt = br.readLine();
            if (userPrompt == null) { System.out.println(); break; }
            if (userPrompt.isBlank()) continue;
            userPrompt = userPrompt.strip();

            // check if user did a command
            if (userPrompt.startsWith("/")) {
                // split everything to get args
                String[] userCommand = userPrompt.split("\\s+", 2);
                Optional<SlashCommand> sc = SlashCommand.fromInput(userCommand[0]);
                if (sc.isEmpty()) {
                    System.out.println("Invalid command!");
                }
                switch (sc.get()) {
                    case HELP:
                        System.out.println("HELP INVOKED");
                        break;
                    case MODEL:
                        System.out.println("MODEL INVOKED");
                        break;
                    case QUIT:
                        System.out.println("QUIT INVOKED");
                        break;
                    case CLEAR_HISTORY:
                        System.out.println("CLEAR INVOKED");
                        break;
                }

            }

        }
        return exitCode;
    }

    private enum SlashCommand {
        HELP ("Show commands (usage: /help)", "/help", "/?"),
        MODEL ("Pick a model (usage: /model [fable, opus, sonnet, haiku])", "/model"),
        QUIT ("Quit the program (usage: /quit)", "/quit", "/exit", "/q"),
        CLEAR_HISTORY ("Clear conversation history (usage: /clear)", "/clear", "/clear-history"),
        ;

        private final String description;
        private final List<String> names;

        SlashCommand(String description, String... names) {
            this.description = description;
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

    }


}
