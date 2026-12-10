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
        char[][] charArray = treeMap.stream().map(String::toCharArray).toArray(char[][]::new);
        for (int ay = 0; ay < charArray.length - 1; ay++) {
            for (int ax = 0; ax < charArray[ax].length - 1; ax++) {
                char currentFirstCorner = charArray[ay][ax];
                if (currentFirstCorner != TREE_CHAR) continue;
                for (int by = ay; by < charArray.length; by++) {
                    for (int bx = ax + 1; bx < charArray[0].length; bx++) {
                        if (ay == by && bx <= ax) continue;

                        char currentSecondCorner = charArray[by][bx];
                        if (currentSecondCorner != TREE_CHAR) continue;

                        int offX = bx - ax;
                        int offY = by - ay;
                        if (offX == 0) continue;

                        // a: i, j
                        // b: k, m
                        // offY = k - i
                        // offX = m - j
                        // c: i + offX, j - offY
                        // d: k + offX , m - offY
                        //
                        //.a...
                        //....b
                        //.....
                        //c....
                        //...d.

                        int cy = ay + offX;
                        int cx = ax - offY;
                        int dy = by + offX;
                        int dx = bx - offY;
                        if (!isInBounds(cx, cy, charArray))
                            continue;
                        if (!isInBounds(dx, dy, charArray))
                            continue;

                        if (charArray[cy][cx] != TREE_CHAR)
                            continue;
                        if (charArray[dy][dx] != TREE_CHAR)
                            continue;

                        squareCount++;
                    }
                }
            }
        }

        System.out.println(squareCount);
    }

    boolean isInBounds(int x, int y, char[][] charArray) {
        if (x < 0)
            return false;
        if (y < 0)
            return false;
        if (y >= charArray.length)
            return false;
        if (x >= charArray[y].length)
            return false;
        return true;
    }
}
