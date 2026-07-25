package com.cognizant.week1;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        // Arrange phase for setup
        calculator = new Calculator();
        System.out.println("Test fixture setup complete.");
    }

    @AfterEach
    void tearDown() {
        calculator = null;
        System.out.println("Test fixture teardown complete.");
    }

    @Test
    @DisplayName("Test addition using Arrange-Act-Assert (AAA) pattern")
    void testAdd_AAAPattern() {
        // Arrange
        int a = 15;
        int b = 25;

        // Act
        int result = calculator.add(a, b);

        // Assert
        assertEquals(40, result, "15 + 25 should equal 40");
    }

    @Test
    @DisplayName("Test assertions: assertEquals, assertTrue, assertFalse, assertNotNull")
    void testAssertions() {
        assertEquals(10, calculator.subtract(20, 10));
        assertTrue(calculator.isPositive(5));
        assertFalse(calculator.isPositive(-5));
        assertNotNull(calculator);
    }
}
