package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {
    private Triangle triangle;

    @BeforeEach
    void setUp() {
        triangle = new Triangle();
    }

    @Test
    void testCalculateArea() {
        // 0.5 * 10 * 5 = 25.0
        assertEquals(25.0, triangle.calculateArea(10.0, 5.0), 0.0001);
    }

    @Test
    void testCalculateAreaWithDecimal() {
        // 0.5 * 7.5 * 4.2 = 15.75
        assertEquals(15.75, triangle.calculateArea(7.5, 4.2), 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
        "10.0, 2.0, 10.0",
        "6.0, 4.0, 12.0",
        "3.0, 5.0, 7.5"
    })
    void testCalculateAreaWithMultipleInputs(double base, double height, double expected) {
        assertEquals(expected, triangle.calculateArea(base, height), 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
        "0.0, 5.0",
        "5.0, 0.0",
        "-4.0, 5.0",
        "5.0, -3.0"
    })
    void testInvalidDimensions(double base, double height) {
        assertThrows(IllegalArgumentException.class,
            () -> triangle.calculateArea(base, height));
    }
}