package com.sewerynk.day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day3 {

    private static char TREE_CHAR = '#';
    private static char GROUD_CHAR = '.';

    public void part1() {
        File file = new File("src/main/java/com/sewerynk/day3/input.txt");
        List<String> treeMap = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                treeMap.add(scanner.next());
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        int squareCount = 0;
        for (int i = 0; i < treeMap.size(); i++) {
            char[] currentRow = treeMap.get(i).toCharArray();
            for (int j = 0; j < treeMap.getFirst().length() - 1; j++) {
                char currentFirstCorner = currentRow[j];
                if (currentFirstCorner != TREE_CHAR) continue;

                for (int k = j + 1; k < currentRow.length; k++) {
                    char currentSecondCorner = currentRow[k];
                    if (currentSecondCorner != TREE_CHAR) continue;

                    int squareSideLength = k - j;
                    if (squareSideLength + i >= treeMap.size()) continue;
                    if (treeMap.get(i + squareSideLength).toCharArray()[j] != TREE_CHAR) continue;
                    if (treeMap.get(i + squareSideLength).toCharArray()[k] != TREE_CHAR) continue;

                    squareCount++;
                }
            }
        }

        System.out.println(squareCount);
    }

    public void part2() {
    }
}