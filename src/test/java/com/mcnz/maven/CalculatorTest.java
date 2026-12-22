package com.mcnz.maven;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    // JUnit Runner is responsible for running our test code
    Calculator calc = new Calculator();

    // Addition test
    @Test
    public void testAddition() {
        int expectedResult = 15;
        int actualResult = calc.add(10, 5);
        assertEquals(expectedResult, actualResult);
    }

    // Subtraction test
    @Test
    public void testSubtraction() {
        int expectedResult = 5;
        int actualResult = calc.sub(10, 5);
        assertEquals(expectedResult, actualResult);
    }
}