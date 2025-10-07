package com.example.web;

import com.example.core.StringUtils;
import com.example.core.MathUtils;
import com.example.service.TextProcessor;
import com.example.service.Calculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Demo {
    
    private static final Logger logger = LoggerFactory.getLogger(Demo.class);
    
    public static void main(String[] args) {
        logger.info("Running Maven Multi-Module Demo");
        
        demonstrateCore();
        demonstrateService();
        
        logger.info("Demo completed successfully");
    }
    
    private static void demonstrateCore() {
        System.out.println("=== Core Module Demo ===");
        
        String text = "hello world";
        System.out.println("Original text: " + text);
        System.out.println("Is empty: " + StringUtils.isEmpty(text));
        System.out.println("Capitalized: " + StringUtils.capitalize(text));
        System.out.println("Reversed: " + StringUtils.reverse(text));
        System.out.println("Word count: " + StringUtils.countWords(text));
        
        System.out.println("\nMath operations:");
        System.out.println("5 + 3 = " + MathUtils.add(5, 3));
        System.out.println("5 * 3 = " + MathUtils.multiply(5, 3));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("Factorial of 5: " + MathUtils.factorial(5));
        System.out.println("GCD of 12 and 18: " + MathUtils.gcd(12, 18));
    }
    
    private static void demonstrateService() {
        System.out.println("\n=== Service Module Demo ===");
        
        TextProcessor textProcessor = new TextProcessor();
        Calculator calculator = new Calculator();
        
        String testText = "maven multi module";
        System.out.println("Processing text: " + testText);
        System.out.println(textProcessor.processText(testText));
        System.out.println("Text validation: " + textProcessor.validateText(testText));
        
        System.out.println("\nCalculator operations:");
        System.out.println("10 + 5 = " + calculator.performCalculation(10, 5, "add"));
        System.out.println("10 * 5 = " + calculator.performCalculation(10, 5, "multiply"));
        System.out.println("GCD of 24 and 36: " + calculator.performCalculation(24, 36, "gcd"));
        
        System.out.println("Is 29 prime? " + calculator.checkPrime(29));
        System.out.println("Factorial of 6: " + calculator.calculateFactorial(6));
        System.out.println("Primes up to 20: " + calculator.generatePrimes(20));
        System.out.println("Average of 10, 20, 30: " + calculator.calculateAverage(10, 20, 30));
    }
}
