package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class providing basic mathematical operations.
 */
public class MathUtils {

    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    /**
     * Returns the maximum of two integers.
     *
     * @param a first integer
     * @param b second integer
     * @return the larger of a and b
     */
    public static int max(int a, int b) {
        logger.debug("max() called with a={}, b={}", a, b);
        int result = (a >= b) ? a : b;
        logger.info("max({}, {}) = {}", a, b, result);
        return result;
    }

    /**
     * Divides two integers.
     *
     * @param a dividend
     * @param b divisor (must not be zero)
     * @return integer result of a / b
     * @throws IllegalArgumentException if b is zero
     */
    public static int divide(int a, int b) {
        logger.debug("divide() called with a={}, b={}", a, b);
        if (b == 0) {
            logger.error("Division by zero attempted: divide({}, {})", a, b);
            throw new IllegalArgumentException("Divider must not be zero");
        }
        int result = a / b;
        logger.info("divide({}, {}) = {}", a, b, result);
        return result;
    }
}
