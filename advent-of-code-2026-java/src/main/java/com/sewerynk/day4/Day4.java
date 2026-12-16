package com.sewerynk.day4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day4 {

    public void part1() {
        File file = new File("src/main/java/com/sewerynk/day4/input.txt");
        List<String> lines = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                lines.add(scanner.next());
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        int noInstructions = 0;

        for (String line : lines) {
            char[] charArray = line.toCharArray();

            for (int assumedSequenceLen = 1; assumedSequenceLen <= charArray.length; assumedSequenceLen++) {
                boolean isSequenceBroken = false;
                Map<Integer, Character> sequenceMap = new HashMap<>();
                for (int i = 0; i < charArray.length; i++) {
                    int key = i % assumedSequenceLen;
                    char nextValue;
                    if (charArray[i] == '?') nextValue = 0;
                    else nextValue = charArray[i];
                    sequenceMap.putIfAbsent(key, nextValue);
                    if (nextValue != sequenceMap.get(key) && nextValue != 0 && sequenceMap.get(key) != 0) {
                        isSequenceBroken = true;
                        break;
                    }
                    if (nextValue != 0)
                        sequenceMap.put(key, nextValue);
                }
                if (isSequenceBroken)
                    continue;

                System.out.println(charArray);
                System.out.println(sequenceMap);
                System.out.println(assumedSequenceLen);
                System.out.println();
                noInstructions += assumedSequenceLen;
                break;
            }
            System.out.println(noInstructions);
        }
    }

    public void part2() {
        File file = new File("src/main/java/com/sewerynk/day4/input.txt");
        List<String> lines = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                lines.add(scanner.next());
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        int noInstructions = 0;

        StringBuilder buffer = new StringBuilder();
        for (String line : lines) {
            buffer.append(line.toCharArray());
        }

        char[] charArray = buffer.toString().toCharArray();

            for (int assumedSequenceLen = 1; assumedSequenceLen <= charArray.length; assumedSequenceLen++) {
                boolean isSequenceBroken = false;
                Map<Integer, Character> sequenceMap = new HashMap<>();
                for (int i = 0; i < charArray.length; i++) {
                    int key = i % assumedSequenceLen;
                    char nextValue;
                    if (charArray[i] == '?') nextValue = 0;
                    else nextValue = charArray[i];
                    sequenceMap.putIfAbsent(key, nextValue);
                    if (nextValue != sequenceMap.get(key) && nextValue != 0 && sequenceMap.get(key) != 0) {
                        isSequenceBroken = true;
                        break;
                    }
                    if (nextValue != 0)
                        sequenceMap.put(key, nextValue);
                }
                if (isSequenceBroken)
                    continue;

                System.out.println(charArray);
                System.out.println(sequenceMap);
                System.out.println(assumedSequenceLen);
                System.out.println();
                noInstructions += assumedSequenceLen;
                break;
            }
            System.out.println(noInstructions);
        }
}