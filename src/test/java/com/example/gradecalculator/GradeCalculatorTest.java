
package com.example.gradecalculator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class GradeCalculatorTest {

    GradeCalculator calculator = new GradeCalculator();

    @Test
    public void testGradeA() {
        assertEquals("A", calculator.calculateGrade(95));
    }

    @Test
    public void testGradeB() {
        assertEquals("B", calculator.calculateGrade(85));
    }

    @Test
    public void testGradeC() {
        assertEquals("C", calculator.calculateGrade(75));
    }

    @Test
    public void testGradeD() {
        assertEquals("D", calculator.calculateGrade(65));
    }

    @Test
    public void testGradeF() {
        assertEquals("F", calculator.calculateGrade(45));
    }

    @Test
    public void testInvalidMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(110));
    }
}
