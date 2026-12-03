package com.sewerynk.day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day2 {

    public void part1() {
        File file = new File("src/main/java/com/sewerynk/day2/input.txt");
        String waypointsPattern = null;
        try (Scanner scanner = new Scanner(file)) {
            if(scanner.hasNext()) {
                waypointsPattern = scanner.next();
            } else {
                throw new RuntimeException("No first line in input file");
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        assert waypointsPattern != null;

        String waypoints = "roygbv";
        Queue<Character> pattern = getPatternAsQueue(waypointsPattern);
        int travelDistance = runRobot(waypoints, pattern);
        System.out.println(travelDistance);
    }

    public void part2() {
        File file = new File("src/main/java/com/sewerynk/day2/input.txt");
        String waypointsPattern = null;
        try (Scanner scanner = new Scanner(file)) {
            if(scanner.hasNext()) {
                waypointsPattern = scanner.next();
            } else {
                throw new RuntimeException("No first line in input file");
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        assert waypointsPattern != null;

        String waypoints = "roygbv";

        String sortedPattern = sortPattern(waypointsPattern, waypoints);

        System.out.println(sortedPattern);
        Queue<Character> pattern = getPatternAsQueue(sortedPattern);
        int travelDistance = runRobot(waypoints, pattern);
        System.out.println(travelDistance);
    }

    private Queue<Character> getPatternAsQueue(String waypointsAsString) {
        char[] waypointPatternArray = waypointsAsString.toCharArray();
        Queue<Character> waypointsToMeet = new ArrayDeque<>();
        for (char c : waypointPatternArray) {
            waypointsToMeet.add(c);
        }
        return waypointsToMeet;
    }

    private int runRobot(String waypoints, Queue<Character> pattern) {
        char[] waypointsArray = waypoints.toCharArray();
        int offset = 0;
        while (pattern.peek() != null) {
            Character currentWaypoint = pattern.poll();
            int i = offset;
            do {
                i++;
            } while(waypointsArray[i % waypointsArray.length] != currentWaypoint);
            offset = i;
        }
        return offset;
    }

    private String sortPattern(String pattern, String waypoints) {
        char[] patternArray = pattern.toCharArray();
        char[] waypointsArray = waypoints.toCharArray();

        char currentWaypoint = waypointsArray[0];
        for (int i = 0; i < patternArray.length - 1; i++){
            int nextWaypointIndex = getWaypointWithLongestDistance(patternArray, waypointsArray, currentWaypoint, i);
            if (i != nextWaypointIndex) {
                patternArray[i] ^= patternArray[nextWaypointIndex];
                patternArray[nextWaypointIndex] ^= patternArray[i];
                patternArray[i] ^= patternArray[nextWaypointIndex];
            }
            currentWaypoint = patternArray[i];
        }
        return String.valueOf(patternArray);
    }

    int getWaypointWithLongestDistance(char[] patternArray, char[] waypointsArray, char currentWaypoint, int offset) {
        int highestDistance = 0;
        int highestDistanceIndex = 0;
        for (int i = offset; i < patternArray.length; i++) {
            int distance = getCharPatternDistance(waypointsArray, currentWaypoint, patternArray[i]);
            if (highestDistance < distance) {
                highestDistance = distance;
                highestDistanceIndex = i;
            }
            if (highestDistance == waypointsArray.length) {
                return highestDistanceIndex;
            }
        }
        return highestDistanceIndex;
    }

    int getCharPatternDistance(char[] patternArray, char currentWaypoint, char nextWaypoint) {
        //roygbv
        //r,r -> 6
        //r,v -> 5
        //r,o -> 1
        int indexC = 0, indexN = 0;
        for (int i = 0; i < patternArray.length; i++) {
            if (patternArray[i] == currentWaypoint) {
                indexC = i;
            }
            if (patternArray[i] == nextWaypoint) {
                indexN = i;
            }
        }
        if (indexN > indexC)
            return indexN - indexC;
        return indexN - indexC + patternArray.length;
    }
}