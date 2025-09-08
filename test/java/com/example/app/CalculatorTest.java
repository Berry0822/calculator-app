package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testSubtract() {
        Calculator calc = new Calculator();
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    void testMultiply() {
        Calculator calc = new Calculator();
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    void testDivide() {
        Calculator calc = new Calculator();
        assertEquals(4.0, calc.divide(20, 5));
    }

    @Test
    void testDivideByZero() {
        Calculator calc = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }
}
