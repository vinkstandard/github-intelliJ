package AdventOfCode2026;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day2 {
    public static String PALETTE = "roygbv";

    public static void main(String[] args) {
        try {
            String input = InputReader.getInputAsString("day2");
            System.out.println("--------------------------------\nPart 1: " + solvePartOne(input) + " | Part 2: " + solvePartTwo(input));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int solvePartOne(String input) {
        int currentPos = 0, totalDistance = 0, len = PALETTE.length();

        for (char c : input.toCharArray()) {
            int targetPos = PALETTE.indexOf(c);
            int steps = (targetPos - currentPos + len) % len;
            totalDistance += (steps == 0 ? len : steps);
            currentPos = targetPos;
        }

        return totalDistance;
    }

    private static int solvePartTwo(String input) {
        Map<Character, Integer> remaining = new HashMap<>();
        for (char c : PALETTE.toCharArray()) {
            remaining.put(c, 0);
        }
        for (char c : input.toCharArray()) {
            remaining.computeIfPresent(c, (_, count) -> count + 1);
        }

        StringBuilder ordered = new StringBuilder(input.length());
        char currentChar = 'r';

        for (int i = 0; i < input.length(); i++) {
            char nextChar = pickFurthestChar(currentChar, remaining);
            ordered.append(nextChar);
            remaining.put(nextChar, remaining.get(nextChar) - 1);
            currentChar = nextChar;
        }

        return solvePartOne(ordered.toString());
    }

    private static char pickFurthestChar(char currentChar, Map<Character, Integer> remaining) {
        if (remaining.get(currentChar) > 0) {
            return currentChar;
        }

        int currentIndex = PALETTE.indexOf(currentChar), len = PALETTE.length();

        for (int stepBack = 1; stepBack < len; stepBack++) {
            int candidateIndex = (currentIndex - stepBack + len) % len;
            char candidate = PALETTE.charAt(candidateIndex);
            if (remaining.get(candidate) > 0) {
                return candidate;
            }
        }

        throw new IllegalStateException("Nessun carattere disponibile nella mappa");
    }
}