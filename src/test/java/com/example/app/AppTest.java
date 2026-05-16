package com.example.app;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class AppTest {

    @Test
    public void testValidMark() {
        assertTrue(App.isValidMark(85));
        assertTrue(App.isValidMark(0));
        assertTrue(App.isValidMark(100));
    }

    @Test
    public void testInvalidMark() {
        assertFalse(App.isValidMark(-1));
        assertFalse(App.isValidMark(101));
    }

    @Test
    public void testCalculateTotal() {
        int total = App.calculateTotal(85, 90, 88);
        assertEquals(263, total);
    }

    @Test
    public void testCalculatePercentage() {
        double percentage = App.calculatePercentage(263, 300);
        assertEquals(87.67, percentage, 0.01);
    }

    @Test
    public void testCalculateGradeAPlus() {
        String grade = App.calculateGrade(95);
        assertEquals("A+", grade);
    }

    @Test
    public void testCalculateGradeA() {
        String grade = App.calculateGrade(87.67);
        assertEquals("A", grade);
    }

    @Test
    public void testCalculateGradeB() {
        String grade = App.calculateGrade(75);
        assertEquals("B", grade);
    }

    @Test
    public void testCalculateGradeFail() {
        String grade = App.calculateGrade(35);
        assertEquals("Fail", grade);
    }
}
