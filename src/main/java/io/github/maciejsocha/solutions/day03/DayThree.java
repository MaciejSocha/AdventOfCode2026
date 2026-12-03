package io.github.maciejsocha.solutions.day03;

import io.github.maciejsocha.utils.FileReader;

import java.util.logging.Logger;

public class DayThree {
    private static final Logger LOGGER = Logger.getLogger(DayThree.class.getName());

    private static final String TEST_FILE_PATH = "src/main/resources/day03/03test.txt";
    private static final String DATA_FILE_PATH = "src/main/resources/day03/03data.txt";

    public static void main(String[] args) {
        LOGGER.info("Day three part 1 answer: " + partOne());
    }

    /**
     * There isn't anything sophisticated about this solution, just pure brute force.
     * Could this be done better -- absolutely yes. Is this enough for the given input -- of course it is.
     *
     * @return answer for part one
     */
    private static int partOne() {
        String data = FileReader.read(DATA_FILE_PATH);
        char[][] map = createMap(data);
        int squares = 0;

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {

                if (map[i][j] == '#') {
                    LOGGER.config("Found tree at: [" + i + ", " + j + "]");
                    int sideLength = 0;

                    for (int k = j + 1; k < map[i].length; k++) {
                        if (map[i][k] == '#') {
                            sideLength = k - j;
                            LOGGER.config("Found second tree in row: " + i + " at position: [" + i + ", " + k + "]");
                            LOGGER.config("Side length: " + sideLength);

                            if (i + sideLength > map.length - 1 || j + sideLength > map[i].length - 1) {
                                LOGGER.config("Square will be out of bound");
                                break;
                            } else {
                                if (map[i + sideLength][j] == '#' && map[i + sideLength][j + sideLength] == '#') {
                                    LOGGER.config("Found square with side length: " + sideLength);
                                    squares++;
                                }
                            }
                        }
                    }
                }
            }
        }

        return squares;
    }

    private static char[][] createMap(String data) {
        char[][] map = new char[data.split("\n").length][data.split("\n")[0].length()];
        for (int i = 0; i < data.split("\n").length; i++) {
            for (int j = 0; j < data.split("\n")[0].length(); j++) {
                map[i][j] = data.split("\n")[i].charAt(j);
            }
        }
        return map;
    }
}
