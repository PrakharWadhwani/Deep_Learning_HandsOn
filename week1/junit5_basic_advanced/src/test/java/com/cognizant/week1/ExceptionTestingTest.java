package com.cognizant.week1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionTestingTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testDivideByZero_ThrowsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10, 0),
                "Dividing by zero should throw IllegalArgumentException"
        );

        assertEquals("Division by zero is not allowed", exception.getMessage());
    }
}
