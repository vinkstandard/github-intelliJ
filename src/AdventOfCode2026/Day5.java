package AdventOfCode2026;

import java.io.IOException;
import java.util.*;

public class Day5 {
    public static void main(String[] args) {
        try {
            String input = InputReader.getInputAsString("day5");
            System.out.println("--------------------------------\nPart 1: " + solvePartOne(input) + " | Part 2: " + solvePartTwo(input));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int solvePartOne(String input) {
        String[] buttons = input.replace("[", "").replace("]", "").split(" ");
        Set<String> uniqueNums = new HashSet<>();
        List<String> currentNums = new ArrayList<>();

        currentNums.add("0");
        uniqueNums.add("0");
        for (int step = 0; step < 3; step++) {
            List<String> toProcess = new ArrayList<>(currentNums);
            currentNums.clear();

            for (String num : toProcess) {
                for (String btn : buttons) {
                    String newNum = handleBtnClick(btn, num, false);
                    currentNums.add(newNum);
                    uniqueNums.add(newNum);
                }
            }
        }
        return uniqueNums.stream().mapToInt(Integer::parseInt).sum();
    }

    public static int solvePartTwo(String input) {
        String[] buttons = input.replace("[", "").replace("]", "").split(" ");
        Set<String> uniqueNums = new HashSet<>();
        Set<String> toVisit = new HashSet<>();

        uniqueNums.add("0");
        toVisit.add("0");
        while (!toVisit.isEmpty()) {
            List<String> tempList = new ArrayList<>(toVisit);
            toVisit.clear();

            for (String num : tempList) {
                for (String btn : buttons) {
                    String result = handleBtnClick(btn, num, true);
                    if (!uniqueNums.contains(result)) {
                        uniqueNums.add(result);
                        toVisit.add(result);
                    }
                }
            }
        }
        return uniqueNums.stream().mapToInt(Integer::parseInt).sum();
    }

    public static String handleBtnClick(String button, String currentValue, boolean part2) {
        int value = Integer.parseInt(currentValue);
        StringBuilder sb = new StringBuilder(currentValue);
        String returnValue;

        if (button.contains("*"))
            returnValue = String.valueOf(value * Integer.parseInt(button.replaceAll("[^0-9]", ""))); // [*A]
        else if (button.contains("/"))
            returnValue = String.valueOf(value / Integer.parseInt(button.replaceAll("[^0-9]", ""))); // [/A]
        else if (button.contains("->")) { // [A->B]
            String[] nums = button.split("->");
            if (currentValue.equals("0")) return nums[1];
            return currentValue.replaceAll(nums[0], nums[1]);
        } else if (button.equals("oct")) { // [oct]
            returnValue = Integer.toOctalString(value);
        } else if (button.equals("bksp")) { // [bksp]
            if (currentValue.length() == 1) return "0";
            return sb.deleteCharAt(sb.length() - 1).toString();
        } else if (currentValue.equals("0")) { // [A]
            returnValue = button;
        } else {
            returnValue = sb.append(button).toString();
        }
        if (part2 && returnValue.length() > 4) {
            return currentValue;
        } else {
            return returnValue;
        }
    }
}