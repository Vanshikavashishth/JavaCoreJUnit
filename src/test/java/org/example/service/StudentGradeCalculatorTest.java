package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentGradeCalculatorTest {

    @Test
    void testAverageAndPass() {

        StudentGradeCalculator calc = new StudentGradeCalculator();

        calc.addMarks(50);
        calc.addMarks(60);

        assertEquals(55, calc.calculateAverage());
        assertEquals("PASS", calc.getResult());
    }

    @Test
    void testFail() {

        StudentGradeCalculator calc = new StudentGradeCalculator();

        calc.addMarks(20);
        calc.addMarks(30);

        assertEquals("FAIL", calc.getResult());
    }

    @Test
    void testNegativeMarks() {

        StudentGradeCalculator calc = new StudentGradeCalculator();

        assertThrows(IllegalArgumentException.class,
                () -> calc.addMarks(-10));
    }
}