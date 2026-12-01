package io.github.maciejsocha.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class FileReader {
    private static final Logger LOGGER = Logger.getLogger(FileReader.class.getName());

    public static String read(String filePath) {
        StringBuilder builder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(filePath), StandardCharsets.UTF_8)) {
            stream.forEach(s -> builder.append(s).append("\n"));
        }
        catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Could not read file: " + filePath, e);
        }

        return  builder.toString();
    }
}
