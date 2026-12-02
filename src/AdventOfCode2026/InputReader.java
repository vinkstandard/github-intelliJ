package AdventOfCode2026;

import java.io.*;
import java.util.ArrayList;

public class InputReader {

    public static ArrayList<String> getInputAsList(String day) throws IOException {
        File file = new File("C:\\Users\\Vink\\Desktop\\AdventOfCode\\2026\\" + day + ".txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        ArrayList<String> input = new ArrayList<>();

        while ((st = br.readLine()) != null) {
            input.add(st);
        }
        return input;
    }

    public static String getInputAsString(String day) throws IOException{
        File file = new File("C:\\Users\\Vink\\Desktop\\AdventOfCode\\2026\\" + day + ".txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        if((st = br.readLine()) != null){
            return st;
        }
        throw new IllegalStateException("File vuoto");
    }
}
