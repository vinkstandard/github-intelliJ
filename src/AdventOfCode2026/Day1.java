package AdventOfCode2026;

import java.io.IOException;
import java.util.*;

public class Day1 {
    public static void main(String[] args) {

        try {
            ArrayList<String> input = InputReader.getInputAsList("day1");
            List<Integer> result = solve(input);
            for (int i = 0; i < result.size(); i++) {
                System.out.println("Part " + (i + 1) + ": " + result.get(i));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Integer> solve(ArrayList<String> input) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (String s : input) {
            map.computeIfPresent(Integer.parseInt(s), (_, v) -> v + 1);
            map.putIfAbsent(Integer.parseInt(s), 1);
        }
        List<Integer> list = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .toList();
        List<Integer> result = new ArrayList<>();
        result.add(list.get(list.size() - 1) * list.get(list.size() - 2) * list.get(list.size() - 3));
        result.add(list.get(0) * list.get(1) * list.get(2));
        return result;
    }
}
