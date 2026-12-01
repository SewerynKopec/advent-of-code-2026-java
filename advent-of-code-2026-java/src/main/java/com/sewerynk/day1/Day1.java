package com.sewerynk.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day1 {

    public void part1() {
        File file = new File("src/main/java/com/sewerynk/day1/input.txt");
        List<Integer> idsAsInt = new ArrayList<>();
        try(Scanner scanner = new Scanner(file)) {
            while(scanner.hasNext()) {
                idsAsInt.add(scanner.nextInt());
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        Map<Integer, Integer> idsCount = new HashMap<>();
        idsAsInt.forEach(id -> {
            idsCount.computeIfAbsent(id, k -> 0);
            idsCount.put(id, idsCount.get(id) + 1);
        });

        List<Integer> idsSortedByCountDesc = sortIdsDesc(idsCount);
        Integer result = multiplyTop3Ints(idsSortedByCountDesc);
        System.out.println(result);
    }

    public void part2() {
        File file = new File("src/main/java/com/sewerynk/day1/input.txt");
        List<Integer> idsAsInt = new ArrayList<>();
        try(Scanner scanner = new Scanner(file)) {
            while(scanner.hasNext()) {
                idsAsInt.add(scanner.nextInt());
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        Map<Integer, Integer> idsCount = new HashMap<>();
        idsAsInt.forEach(id -> {
            idsCount.computeIfAbsent(id, k -> 0);
            idsCount.put(id, idsCount.get(id) + 1);
        });

        List<Integer> idsSortedByCountDesc = sortIdsDesc(idsCount);
        Integer result = multiplyLast3Ints(idsSortedByCountDesc);
        System.out.println(result);
    }

    private List<Integer> sortIdsDesc(Map<Integer, Integer> idsToSort) {
        List<Map.Entry<Integer, Integer>> unsortedList = new ArrayList<>(idsToSort.entrySet());
        List<Integer> sortedList = unsortedList.stream().sorted((entryA, entryB) -> {
            return Integer.compare(entryB.getValue(), entryA.getValue());
        }).map(Map.Entry::getKey).toList();

        return sortedList;
    }

    private Integer multiplyTop3Ints(List<Integer> inputList) {
        if (inputList.size() < 3) throw new RuntimeException("Can't return if list has less than 3 elements");
        return inputList.get(0) * inputList.get(1) * inputList.get(2);
    }

    private Integer multiplyLast3Ints(List<Integer> inputList) {
        if (inputList.size() < 3) throw new RuntimeException("Can't return if list has less than 3 elements");
        int size = inputList.size();
        return inputList.get(size - 1) * inputList.get(size - 2) * inputList.get(size - 3);
    }
}
