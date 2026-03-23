package com.train.app;

import java.util.ArrayList;
import java.util.List;

public class TrainConsistAppUC2 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC2 ===");

        // Step 1: Initialize passenger bogies list
        List<String> passengerBogies = new ArrayList<>();

        // Step 2: Add bogies dynamically
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Passenger bogies after addition: " + passengerBogies);

        // Step 3: Remove one bogie (AC Chair)
        passengerBogies.remove("AC Chair");
        System.out.println("Passenger bogies after removal of AC Chair: " + passengerBogies);

        // Step 4: Check if Sleeper exists
        boolean hasSleeper = passengerBogies.contains("Sleeper");
        System.out.println("Does the train have Sleeper bogie? " + hasSleeper);

        // Step 5: Final state of the list
        System.out.println("Final passenger bogies: " + passengerBogies);

        System.out.println("Program continues...");
    }
}