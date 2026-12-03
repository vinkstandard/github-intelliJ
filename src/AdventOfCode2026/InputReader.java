package AdventOfCode2026;

import java.io.*;
import java.util.ArrayList;

public class InputReader {
    public static String FILEPATH = "C:\\Users\\Vink\\Desktop\\AdventOfCode\\2026\\";

    public static ArrayList<String> getInputAsList(String day) throws IOException {
        File file = new File(FILEPATH + day + ".txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        ArrayList<String> input = new ArrayList<>();

        while ((st = br.readLine()) != null) {
            input.add(st);
        }
        return input;
    }

    public static String getInputAsString(String day) throws IOException{
        File file = new File(FILEPATH + day + ".txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        if((st = br.readLine()) != null){
            return st;
        }
        throw new IllegalStateException("File vuoto");
    }

    public static char[][] getInputAsGrid(String day) throws IOException{
        File file = new File(FILEPATH + day + ".txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        ArrayList<String> input = new ArrayList<>();

        while ((st = br.readLine()) != null) {
            input.add(st);
        }
        char[][] grid = new char[input.size()][input.getFirst().length()];
        for(int i = 0; i < input.size(); i++){
            grid[i] = input.get(i).toCharArray();
        }
        return grid;
    }
}
