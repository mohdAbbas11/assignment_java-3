package com.example.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtils {
    
    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);
    
    public static int add(int a, int b) {
        logger.debug("Adding {} + {}", a, b);
        return a + b;
    }
    
    public static int multiply(int a, int b) {
        logger.debug("Multiplying {} * {}", a, b);
        return a * b;
    }
    
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        logger.debug("Checking if {} is prime", number);
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        logger.debug("Calculating factorial of {}", n);
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    public static int gcd(int a, int b) {
        logger.debug("Calculating GCD of {} and {}", a, b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
}
