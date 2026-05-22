package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Simple Calculator Class
 * Provides basic arithmetic operations
 */
public class Calculator {
    private static final Logger logger = LogManager.getLogger(Calculator.class);

    /**
     * Add two numbers
     * @param a First number
     * @param b Second number
     * @return Sum of a and b
     */
    public int add(int a, int b) {
        logger.debug("Adding {} and {}", a, b);
        return a + b;
    }

    /**
     * Subtract two numbers
     * @param a First number
     * @param b Second number
     * @return Difference of a and b
     */
    public int subtract(int a, int b) {
        logger.debug("Subtracting {} from {}", b, a);
        return a - b;
    }

    /**
     * Multiply two numbers
     * @param a First number
     * @param b Second number
     * @return Product of a and b
     */
    public int multiply(int a, int b) {
        logger.debug("Multiplying {} and {}", a, b);
        return a * b;
    }

    /**
     * Divide two numbers
     * @param a Dividend
     * @param b Divisor
     * @return Quotient of a divided by b
     * @throws ArithmeticException if b is zero
     */
    public int divide(int a, int b) {
        if (b == 0) {
            logger.error("Division by zero attempted!");
            throw new ArithmeticException("Cannot divide by zero");
        }
        logger.debug("Dividing {} by {}", a, b);
        return a / b;
    }
}
