package com.michaeleisemann.fosh;

import io.micronaut.configuration.picocli.MicronautFactory;
import io.micronaut.context.ApplicationContext;
import io.micronaut.context.env.Environment;
import jakarta.inject.Inject;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.io.IOException;

@Command(name = "fosh", description = "LLM harness",
        mixinStandardHelpOptions = true)
public class FoshCommand implements Runnable {

    @Option(names = {"-v", "--verbose"}, description = "...")
    boolean verbose;

    @Option(names = {"-m", "--model"},
            description = "Model to use (${COMPLETION-CANDIDATES})%ndefault: sonnet",
            defaultValue = "sonnet"
    )
    Model model;


    @Inject
    Repl repl;

    public static void main(String[] args) throws Exception {
        int exitCode = 1;
        try (ApplicationContext context = ApplicationContext.builder()
                .environments(Environment.CLI)
                .mainClass(FoshCommand.class)
                .deduceEnvironment(false)
                .banner(false)
                .start()) {
            CommandLine cli = new CommandLine(FoshCommand.class, new MicronautFactory(context));
            cli.setCaseInsensitiveEnumValuesAllowed(true);
            exitCode = cli.execute(args);
        }
        System.exit(exitCode);
    }

    public void run() {
        // business logic here
        if (verbose) {
            System.out.println("Hi!");
        }

        try {
            repl.loop(model);
        } catch (IOException e) {
            throw new RuntimeException(e);

        }
    }
}
