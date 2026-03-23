package com.train.app;

import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // Step 1: Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Initialize Train Consist
        List<String> trainConsist = new ArrayList<>();

        // Step 3: Display Initial State
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // Step 4: Continue Program
        System.out.println("Program continues...");
    }
}