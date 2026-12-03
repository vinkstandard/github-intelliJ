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
        int height = input.length, width = input[0].length;
        int result = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (input[y][x] == '.') continue;
                if (x + 1 < width && y + 1 < height) {
                    result += searchNormalSquare(input, x, y, height, width);
                }
                // se siamo alla fine del rigo, sia verticale che orizzontale, allora non può esserci un quadrato
            }
        }
        return result;
    }

    public static int solvePartTwo(char[][] input) {
        debugPrintGrid(input);
        int height = input.length, width = input[0].length;
        int result = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (input[y][x] == '.') continue;
                if (x + 1 < width && y + 1 < height) {
                    result += searchWeirdSquares(input, x, y, height, width);
                }
            }
        }
        // aggiungiamo il conto dei quadrati normali
        return result + solvePartOne(input);
    }

    public static int searchNormalSquare(char[][] input, int x, int y, int height, int width) {
        int result = 0;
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
        return result;
    }

    public static int searchWeirdSquares(char[][] input, int x, int y, int height, int width) {
        int result = 0;
        for (int i = y + 1; i < height; i++) {
            for (int j = x + 1; j < width; j++) {
                // trovato un secondo punto possibile per formare un quadrato, tocca controllare gli altri 2
                if (input[i][j] == '#') {
                    int vectorValueY = i - y, vectorValueX = j - x;
                    int[] thirdVector = new int[]{i + vectorValueX, j - vectorValueY};
                    if(isOutOfBounds(thirdVector, height, width) || input[thirdVector[0]][thirdVector[1]] != '#') continue;
                    int[] forthVector = new int[]{thirdVector[0] - vectorValueY, thirdVector[1] - vectorValueX};
                    if(isOutOfBounds(forthVector, height, width) || input[forthVector[0]][forthVector[1]] != '#') continue;
                    result++;
                }
            }
        }
        return result;
    }

    public static boolean isOutOfBounds(int[] vector, int height, int width){
        return (vector[0] >= height || vector[0] < 0) || (vector[1] >= width || vector[1] < 0);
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
