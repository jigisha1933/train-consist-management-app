package com.train.app;

import java.util.HashMap;
import java.util.Map;

public class TrainConsistAppUC6 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC6 ===");

        // Step 1: Initialize HashMap for bogie capacities
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // Step 2: Insert bogies and their capacities
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 60);
        bogieCapacityMap.put("First Class", 40);

        // Step 3: Iterate over map and display bogie capacities
        System.out.println("Bogie Capacities:");
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " seats");
        }

        System.out.println("Program continues...");
    }
}