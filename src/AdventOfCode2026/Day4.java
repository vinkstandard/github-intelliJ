package AdventOfCode2026;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Day4 {
    public static void main(String[] args) {
        try {
            ArrayList<String> input = InputReader.getInputAsList("day4");
            System.out.println("--------------------------------\nPart 1: " + solvePartOne(input) + " | Part 2: " + solvePartTwo(input));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int solvePartOne(ArrayList<String> input) {
        int result = 0;
        for (String s : input) {
            result += getMinLength(s);
        }
        return result;
    }

    public static int solvePartTwo(ArrayList<String> input) {
        StringBuilder sb = new StringBuilder();
        for (String s : input) {
            sb.append(s);
        }
        return getMinLength(sb.toString());
    }

    public static int getMinLength(String barcode) {

        for (int currentLength = 1; currentLength < barcode.length(); currentLength++) {

            // inizializziamo la sequenza crescente, e la settiamo con tutti "?"
            final char[] sequence = new char[currentLength];
            Arrays.fill(sequence, '?');

            boolean found = true;

            // iteriamo sul barcode
            for (int i = 0; i < barcode.length(); i++) {
                // i % currentLength tiene traccia in quale indice della sequenza corta mi trovo, mentre i tiene traccia degli indici del barcode
                int sequenceIndex = i % currentLength;
                char sequenceColor = sequence[sequenceIndex];
                char barcodeColor = barcode.charAt(i);

                // se la sequenza ha un "?" in questa pos mentre il barcode ha il colore, rimpiazziamo il "?" con il colore nel barcode
                if (sequenceColor == '?' && barcodeColor != '?') {
                    sequence[sequenceIndex] = barcodeColor;
                }
                // se invece sia che la sequenza che il barcode hanno un colore in questa pos, ma il colore è diverso, usciamo
                else if (barcodeColor != '?' && sequenceColor != barcodeColor) {
                    found = false;
                    break;
                }
            }
            // se l'abbiamo trovato, restituiamo la lunghezza, altrimenti la lunghezza sarà la lunghezza effettiva del barcode
            if (found) {
                return currentLength;
            }
        }
        return barcode.length();
    }
}
