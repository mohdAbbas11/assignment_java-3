package com.example.service;

import com.example.core.MathUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.stream.IntStream;

public class Calculator {
    
    private static final Logger logger = LoggerFactory.getLogger(Calculator.class);
    
    public int performCalculation(int a, int b, String operation) {
        logger.info("Performing {} operation on {} and {}", operation, a, b);
        
        switch (operation.toLowerCase()) {
            case "add":
                return MathUtils.add(a, b);
            case "multiply":
                return MathUtils.multiply(a, b);
            case "gcd":
                return MathUtils.gcd(a, b);
            default:
                logger.error("Unsupported operation: {}", operation);
                throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }
    
    public boolean checkPrime(int number) {
        logger.info("Checking if {} is prime", number);
        return MathUtils.isPrime(number);
    }
    
    public int calculateFactorial(int n) {
        logger.info("Calculating factorial of {}", n);
        return MathUtils.factorial(n);
    }
    
    public List<Integer> generatePrimes(int limit) {
        logger.info("Generating prime numbers up to {}", limit);
        return IntStream.rangeClosed(2, limit)
                       .filter(MathUtils::isPrime)
                       .boxed()
                       .toList();
    }
    
    public double calculateAverage(int... numbers) {
        if (numbers.length == 0) {
            logger.warn("No numbers provided for average calculation");
            return 0.0;
        }
        
        int sum = 0;
        for (int num : numbers) {
            sum = MathUtils.add(sum, num);
        }
        
        double average = (double) sum / numbers.length;
        logger.info("Calculated average: {} for {} numbers", average, numbers.length);
        return average;
    }
}
