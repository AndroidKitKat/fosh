package com.michaeleisemann.fosh;

import jakarta.inject.Singleton;

@Singleton
public class Repl {

    private enum Commands {
        HELP  ("/help"),
        MODEL ("/model"),
        QUIT  ("/quit");
        private final String command;

        Commands(String command) {
            this.command = command;
        }
    }


}
