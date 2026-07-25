package com.cognizant.week1;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderedTests {

    @Test
    @Order(1)
    void firstTest() {
        System.out.println("Executing Step 1: Initializing configuration");
        assertTrue(true);
    }

    @Test
    @Order(2)
    void secondTest() {
        System.out.println("Executing Step 2: Processing transaction");
        assertTrue(true);
    }

    @Test
    @Order(3)
    void thirdTest() {
        System.out.println("Executing Step 3: Verifying final state");
        assertTrue(true);
    }
}
