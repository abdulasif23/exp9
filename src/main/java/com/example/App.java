package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Main Application Class
 * Entry point for the Maven Java Project
 */
public class App {
    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("Application started successfully!");
        
        // Create a sample calculator instance
        Calculator calculator = new Calculator();
        
        // Perform some operations
        int addition = calculator.add(10, 20);
        int subtraction = calculator.subtract(30, 10);
        int multiplication = calculator.multiply(5, 6);
        int division = calculator.divide(100, 5);
        
        // Display results
        System.out.println("=== Calculator Results ===");
        System.out.println("10 + 20 = " + addition);
        System.out.println("30 - 10 = " + subtraction);
        System.out.println("5 * 6 = " + multiplication);
        System.out.println("100 / 5 = " + division);
        
        logger.info("All calculations completed successfully!");
        System.out.println("\nApplication finished!");
    }
}
