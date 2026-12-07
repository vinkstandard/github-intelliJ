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
        System.out.println(Arrays.toString(buttons));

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

        while(!toVisit.isEmpty()){
            List<String> tempList = new ArrayList<>(toVisit);
            toVisit.clear();

            for(String num : tempList){
                for(String btn : buttons) {
                    String result = handleBtnClick(btn, num, true);
                    if(!uniqueNums.contains(result)){
                        uniqueNums.add(result);
                        toVisit.add(result);
                    }
                }
            }
        }
        return uniqueNums.stream().mapToInt(Integer::parseInt).sum();
    }



    // parsing madness
    public static String handleBtnClick(String button, String currentValue, boolean part2) {
        int value = Integer.parseInt(currentValue);

        // [*A]
        if (button.contains("*")){
            String result = String.valueOf(value * Integer.parseInt(button.replaceAll("[^0-9]", "")));
            if(result.length() > 4 && part2) return currentValue;
            return result;

        }
        // [/A]
        if (button.contains("/")){
            String result = String.valueOf(value / Integer.parseInt(button.replaceAll("[^0-9]", "")));
            if(result.length() > 4 && part2) return currentValue;
            return result;

        }

        // [A->B]
        if (button.contains("->")) {
            String[] nums = button.split("->");
            if (currentValue.equals("0")) return nums[1];
            return currentValue.replaceAll(nums[0], nums[1]);
        }

        // [oct]
        if (button.equals("oct")){
            String oct = Integer.toOctalString(value);
            if(oct.length() > 4 && part2) return currentValue;
            return oct;
        }

        StringBuilder sb = new StringBuilder(currentValue);
        // [bksp]
        if (button.equals("bksp")) {
            if (currentValue.length() == 1) return "0";
            return sb.deleteCharAt(sb.length() - 1).toString();
        }

        // [A]
        if (currentValue.equals("0")) {
            return button;
        } else {
            if(currentValue.length() + 1 > 4 && part2) return currentValue;
            return sb.append(button).toString();
        }
    }
}
