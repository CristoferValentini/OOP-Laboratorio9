package it.unibo.mvc;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/**
 * Application controller. Performs the I/O.
 */
public final class Controller {
    private static final String USER_HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String EXTENSION = ".txt";
    private static final String DEFAULT_FILE_NAME = "output";
    private static final File DEFAULT_FILE = new File(USER_HOME + SEPARATOR + DEFAULT_FILE_NAME + EXTENSION);
    private File currentFile;

    Controller() {
        this.currentFile = DEFAULT_FILE;
    }

    void setCurrentFile(final File newFile) {
        this.currentFile = Objects.requireNonNull(newFile);
    }

    File getCurrentFile() {
        return this.currentFile;
    }

    String getCurrentFilePath() {
        return this.currentFile.getPath();
    }

    void writeOnCurrentFile(final String string) throws IOException {
        try (PrintStream newPrintStream = new PrintStream(this.currentFile, StandardCharsets.UTF_8)) {
            newPrintStream.print(string);
        }
    }
}
