package com.aoc.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InputReader {
    public static List<String> readInput(String day) {
        try {
            return Files.readAllLines(Path.of("src/main/resources/inputs/" + day + ".txt"));
        } catch (IOException exception) {
            throw new RuntimeException("Could not read input file for " + day, exception);
        }
    }
}
