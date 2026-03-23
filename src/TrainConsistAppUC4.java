package com.train.app;

import java.util.LinkedList;

public class TrainConsistAppUC4 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC4 ===");

        // Step 1: Initialize LinkedList for train consist
        LinkedList<String> trainConsist = new LinkedList<>();

        // Step 2: Add bogies in order
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Train consist after initial addition: " + trainConsist);

        // Step 3: Insert Pantry Car at position 2 (0-based index)
        trainConsist.add(2, "Pantry Car");
        System.out.println("Train consist after inserting Pantry Car at position 2: " + trainConsist);

        // Step 4: Remove first and last bogie
        trainConsist.removeFirst(); // removes Engine
        trainConsist.removeLast();  // removes Guard
        System.out.println("Train consist after removing first and last bogie: " + trainConsist);

        System.out.println("Program continues...");
    }
}