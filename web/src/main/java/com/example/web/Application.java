package com.example.web;

import com.example.service.TextProcessor;
import com.example.service.Calculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Scanner;

public class Application {
    
    private static final Logger logger = LoggerFactory.getLogger(Application.class);
    private static final TextProcessor textProcessor = new TextProcessor();
    private static final Calculator calculator = new Calculator();
    
    public static void main(String[] args) {
        logger.info("Starting Multi-Module Application");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    handleTextProcessing(scanner);
                    break;
                case 2:
                    handleCalculation(scanner);
                    break;
                case 3:
                    handlePrimeGeneration(scanner);
                    break;
                case 4:
                    logger.info("Exiting application");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Multi-Module Application ===");
        System.out.println("1. Text Processing");
        System.out.println("2. Mathematical Calculations");
        System.out.println("3. Prime Number Generation");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
    
    private static void handleTextProcessing(Scanner scanner) {
        System.out.print("Enter text to process: ");
        String input = scanner.nextLine();
        
        String result = textProcessor.processText(input);
        System.out.println("Result: " + result);
        
        boolean isValid = textProcessor.validateText(input);
        System.out.println("Text is valid: " + isValid);
    }
    
    private static void handleCalculation(Scanner scanner) {
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter operation (add/multiply/gcd): ");
        String operation = scanner.nextLine();
        
        try {
            int result = calculator.performCalculation(a, b, operation);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void handlePrimeGeneration(Scanner scanner) {
        System.out.print("Enter limit for prime generation: ");
        int limit = scanner.nextInt();
        
        var primes = calculator.generatePrimes(limit);
        System.out.println("Prime numbers up to " + limit + ": " + primes);
    }
}
