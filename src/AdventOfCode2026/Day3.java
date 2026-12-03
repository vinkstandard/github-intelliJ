package AdventOfCode2026;

import java.io.IOException;

public class Day3 {
    public static void main(String[] args) {
        try {
            char[][] input = InputReader.getInputAsGrid("day3");
            System.out.println("--------------------------------\nPart 1: " + solvePartOne(input) + " | Part 2: " + solvePartTwo(input));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int solvePartOne(char[][] input) {
        debugPrintGrid(input);
        int height = input.length, width = input[0].length;
        int result = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (input[y][x] == '.') continue;

                if (x + 1 < width && y + 1 < height) {
                    for (int i = x + 1; i < width; i++) {
                        if (input[y][i] == '#') {
                            int newY = y + (i - x), newX = x + (i - x);
                            if (newY < height && newX < width) {
                                if (input[newY][x] == '#' && input[newY][newX] == '#') {
                                    result++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    public static int solvePartTwo(char[][] input) {
        return 0;
    }

    public static void debugPrintGrid(char[][] input) {
        for (char[] chars : input) {
            for (int j = 0; j < input[0].length; j++) {
                System.out.print(chars[j] + " ");
            }
            System.out.println();
        }
    }
}
