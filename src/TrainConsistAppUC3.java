package com.train.app;

import java.util.HashSet;
import java.util.Set;

public class TrainConsistAppUC3 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC3 ===");

        // Step 1: Initialize HashSet for bogie IDs
        Set<String> bogieIDs = new HashSet<>();

        // Step 2: Add bogie IDs (including duplicates)
        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG103");
        bogieIDs.add("BG101"); // duplicate
        bogieIDs.add("BG102"); // duplicate

        // Step 3: Display final set of unique bogie IDs
        System.out.println("Unique bogie IDs in the train: " + bogieIDs);

        System.out.println("Program continues...");
    }
}