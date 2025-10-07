package com.example.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StringUtils {
    
    private static final Logger logger = LoggerFactory.getLogger(StringUtils.class);
    
    public static boolean isEmpty(String str) {
        logger.debug("Checking if string is empty: {}", str);
        return str == null || str.trim().isEmpty();
    }
    
    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        logger.debug("Capitalizing string: {}", str);
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    public static String reverse(String str) {
        if (isEmpty(str)) {
            return str;
        }
        logger.debug("Reversing string: {}", str);
        return new StringBuilder(str).reverse().toString();
    }
    
    public static int countWords(String str) {
        if (isEmpty(str)) {
            return 0;
        }
        logger.debug("Counting words in string: {}", str);
        String[] words = str.trim().split("\\s+");
        return words.length;
    }
}
