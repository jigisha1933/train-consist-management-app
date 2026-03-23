package com.train.app;

import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistAppUC5 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC5 ===");

        // Step 1: Initialize LinkedHashSet for train formation
        Set<String> trainFormation = new LinkedHashSet<>();

        // Step 2: Attach bogies (including a duplicate)
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");
        trainFormation.add("Sleeper"); // duplicate intentionally

        // Step 3: Display final train formation (order preserved, duplicates ignored)
        System.out.println("Train formation (order preserved, unique bogies): " + trainFormation);

        System.out.println("Program continues...");
    }
}