package io.github.maciejsocha.solutions.day02;

import io.github.maciejsocha.utils.FileReader;

import java.util.logging.Logger;

public class DayTwo {
    private static final Logger LOGGER = Logger.getLogger(DayTwo.class.getName());
    private static final String SEQUENCE = "roygbv";
    private static final String TEST_FILE_PATH = "src/main/resources/day02/02test.txt";
    private static final String DATA_FILE_PATH = "src/main/resources/day02/02data.txt";

    public static void main(String[] args) {
        LOGGER.info("Day two part 1 answer: " + partOne());
    }

    private static long partOne() {
        String data = FileReader.read(DATA_FILE_PATH);
        int distance = 0;
        char startingPoint = 'r';

        distance += calculateDistance(startingPoint, data.toCharArray()[0]);
        startingPoint = data.toCharArray()[0];
        for (int i = 1; i< data.length(); i++) {
            char x = data.toCharArray()[i];
            distance += calculateDistance(startingPoint, x);
            startingPoint = x;
        }

        return distance;
    }

    private static int calculateDistance(char starting, char target) {
        if (starting == target) return SEQUENCE.length();

        int distance = 1;
        char[] seq = ((SEQUENCE.split(String.valueOf(starting)).length == 1 ? "" : SEQUENCE.split(String.valueOf(starting))[1]) + SEQUENCE).toCharArray();
        for (char x : seq) {
            if (x == target) return distance;
            distance++;
        }
        return 0;
    }
}
