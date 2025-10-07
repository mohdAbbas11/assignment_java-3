package com.example.service;

import com.example.core.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.List;

public class TextProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(TextProcessor.class);
    
    public String processText(String input) {
        if (StringUtils.isEmpty(input)) {
            logger.warn("Input text is empty or null");
            return "No text to process";
        }
        
        logger.info("Processing text: {}", input);
        
        String capitalized = StringUtils.capitalize(input);
        int wordCount = StringUtils.countWords(input);
        String reversed = StringUtils.reverse(input);
        
        return String.format("Original: %s, Capitalized: %s, Words: %d, Reversed: %s", 
                           input, capitalized, wordCount, reversed);
    }
    
    public List<String> processMultipleTexts(String... texts) {
        logger.info("Processing {} texts", texts.length);
        return Arrays.stream(texts)
                     .map(this::processText)
                     .toList();
    }
    
    public boolean validateText(String text) {
        if (StringUtils.isEmpty(text)) {
            return false;
        }
        
        int wordCount = StringUtils.countWords(text);
        boolean isValid = wordCount > 0 && text.length() <= 1000;
        
        logger.debug("Text validation result: {} for text with {} words", isValid, wordCount);
        return isValid;
    }
}
