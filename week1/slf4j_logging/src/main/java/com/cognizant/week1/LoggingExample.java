package com.cognizant.week1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingExample {

    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {
        logger.info("Initializing SLF4J + Logback application...");

        // Exercise 1: Logging Error Messages and Warning Levels
        logger.warn("Warning: Database connection latency is higher than expected.");
        logger.error("Error: Failed to process payment for Transaction ID #98765.");

        // Exercise 2: Parameterized Logging
        String username = "JohnDoe";
        int attemptCount = 3;
        logger.info("User {} attempted login {} times.", username, attemptCount);
        logger.warn("Security Alert: User {} has exceeded max login attempts ({})", username, attemptCount);

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            logger.error("Exception caught in main execution: {}", e.getMessage(), e);
        }

        logger.info("Application execution completed successfully.");
    }
}
