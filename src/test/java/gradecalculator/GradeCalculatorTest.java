package gradecalculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    @Test
    void testCalculateAverage() {

        double[] marks = {70, 80, 90};

        double result = GradeCalculator.calculateAverage(marks);

        assertEquals(80.0, result, 0.001);
    }

    @Test
    void testStudentPasses() {
        boolean result = GradeCalculator.hasPassed(80, 40);

        assertTrue(result);
    }

    @Test
    void testStudentFails() {
        boolean result = GradeCalculator.hasPassed(30, 40);

        assertFalse(result);
    }

    @Test
    void testInvalidMark() {
        double[] marks = {70, 120, 90};

        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testEmptyMarks() {
        double[] marks = {};

        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testMinimumMark() {
        double[] marks = {0};

        assertEquals(0.0, GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testMaximumMark() {
        double[] marks = {100};

        assertEquals(100.0, GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testPassingBoundary() {
        boolean result = GradeCalculator.hasPassed(40, 40);

        assertTrue(result);
    }

    @Test
    void testNegativeMark() {
        double[] marks = {-1, 70};

        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testMarkAbove100() {
        double[] marks = {80, 101};

        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateAverage(marks));
    }


}
