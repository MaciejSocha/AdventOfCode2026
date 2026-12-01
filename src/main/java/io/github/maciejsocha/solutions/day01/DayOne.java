package io.github.maciejsocha.solutions.day01;

import io.github.maciejsocha.utils.FileReader;

import java.util.*;
import java.util.logging.Logger;

public class DayOne {
    private static final Logger LOGGER = Logger.getLogger(DayOne.class.getName());

    private static final String TEST_FILE_PATH = "src/main/resources/day01/01test.txt";
    private static final String DATA_FILE_PATH = "src/main/resources/day01/01data.txt";

    public static void main(String[] args) {
        LOGGER.info("Day one part 1 answer: " + partOne());
        LOGGER.info("Day one part 2 answer: " + partTwo());
    }

    public static long partOne() {
        String data = FileReader.read(DATA_FILE_PATH);
        Map<Integer, Integer> elements = new HashMap<>();

        data.lines().forEach(line -> {
            int currentValue = Integer.parseInt(line);
            if (elements.containsKey(currentValue)) {
                elements.put(currentValue, elements.get(currentValue) + 1);
            } else {
                elements.put(currentValue, 1);
            }
        });

        List<Integer> values = elements.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .toList();

        assert values.size() >= 3;
        return (long)values.get(0) * (long)values.get(1) * (long)values.get(2);
    }

    public static long partTwo() {
        String data = FileReader.read(DATA_FILE_PATH);
        Map<Integer, Integer> elements = new HashMap<>();

        data.lines().forEach(line -> {
            int currentValue = Integer.parseInt(line);
            if (elements.containsKey(currentValue)) {
                elements.put(currentValue, elements.get(currentValue) + 1);
            } else {
                elements.put(currentValue, 1);
            }
        });

        List<Integer> values = elements.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .map(Map.Entry::getKey)
                .toList();

        assert values.size() >= 3;
        return (long)values.get(0) * (long)values.get(1) * (long)values.get(2);
    }
}
