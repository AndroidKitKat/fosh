package com.michaeleisemann.fosh;

import jakarta.inject.Singleton;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;


@Singleton
public class Repl {

    public int loop(Model model) throws IOException {
        Model currentModel = model;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int exitCode = 0;
        while(true) {
            System.out.printf("(%s) > ", currentModel.getSlug());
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
                    continue;
                }

                switch (sc.get()) {
                    case HELP:
                        System.out.println(SlashCommand.helpString());
                        break;
                    case MODEL:
                        // try to get a model base on usercommand[1]
                        Optional<Model> newModel = Model.fromInput(userCommand[1]);
                        if (newModel.isEmpty()) {
                            System.out.printf("Not a valid model, choose from: %s", Arrays.stream(Model.values()).map(m -> m.name().toLowerCase()).collect(Collectors.joining(", ")));
                        }

                        currentModel = newModel.get();
                        break;
                    case QUIT:
                        System.out.println("QUIT INVOKED");
                        return 0;
                    case CLEAR_HISTORY:
                        System.out.println("CLEAR INVOKED");
                        break;
                }

            }

        }
        return exitCode;
    }



}
