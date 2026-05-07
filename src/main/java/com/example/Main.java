package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Application entry point demonstrating MathUtils usage.
 */
public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== MathUtils Demo Application Started ===");

        // Demo: max()
        int maxResult = MathUtils.max(42, 17);
        logger.info("Result of max(42, 17) → {}", maxResult);

        // Demo: divide()
        int divResult = MathUtils.divide(100, 4);
        logger.info("Result of divide(100, 4) → {}", divResult);

        // Demo: divide by zero (handled gracefully)
        try {
            MathUtils.divide(10, 0);
        } catch (IllegalArgumentException e) {
            logger.warn("Caught expected exception: {}", e.getMessage());
        }

        logger.info("=== Application Finished ===");
    }
}
