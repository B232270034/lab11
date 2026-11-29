package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    @Test
    void letterGrade_returnsExactGrades() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-1));

        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(101));
    }

    @Test
    void gpa_returnsExactAverage() {
        assertEquals(3.5,
                calc.gpa(new double[]{95, 85}), 1e-9);

        assertEquals(1.5,
                calc.gpa(new double[]{75, 65}), 1e-9);

        assertEquals(0.0,
                calc.gpa(new double[]{40}), 1e-9);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(null));

        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_returnsExactPercent() {
        assertEquals(100,
                calc.scholarship(3.9, 16, false));

        assertEquals(70,
                calc.scholarship(3.5, 13, false));

        assertEquals(50,
                calc.scholarship(3.1, 5, false));

        assertEquals(0,
                calc.scholarship(2.0, 1, false));

        assertEquals(0,
                calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.1, 10, false));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.0, -1, false));
    }

    // B2 - Letter grade boundary tests

    @Test
    void letterGrade_boundary90() {
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));
    }

    @Test
    void letterGrade_boundary80() {
        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));
    }

    @Test
    void letterGrade_boundary70() {
        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));
    }

    @Test
    void letterGrade_boundary60() {
        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
    }

    @Test
    void letterGrade_minimumAndMaximum() {
        assertEquals("F", calc.letterGrade(0));
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void letterGrade_outsideBoundaries_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-0.01));
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(100.01));
    }

    // B2 - GPA tests

    @Test
    void gpa_allLetterGrades() {
        assertEquals(4.0, calc.gpa(new double[]{90}), 1e-9);
        assertEquals(3.0, calc.gpa(new double[]{80}), 1e-9);
        assertEquals(2.0, calc.gpa(new double[]{70}), 1e-9);
        assertEquals(1.0, calc.gpa(new double[]{60}), 1e-9);
        assertEquals(0.0, calc.gpa(new double[]{0}), 1e-9);
    }

    @Test
    void gpa_mixedGrades() {
        assertEquals(2.0,
                calc.gpa(new double[]{100, 80, 70, 60, 0}),
                1e-9);
    }

    @Test
    void gpa_invalidScore_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{90, -1}));
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{101}));
    }

    // B2 - Scholarship boundary tests

    @Test
    void scholarship_exact38And15_returns100() {
        assertEquals(100,
                calc.scholarship(3.8, 15, false));
    }

    @Test
    void scholarship_below38_returns70() {
        assertEquals(70,
                calc.scholarship(3.79, 15, false));
    }

    @Test
    void scholarship_below15Credits_returns70() {
        assertEquals(70,
                calc.scholarship(3.8, 14, false));
    }

    @Test
    void scholarship_exact34And12_returns70() {
        assertEquals(70,
                calc.scholarship(3.4, 12, false));
    }

    @Test
    void scholarship_below34_returns50() {
        assertEquals(50,
                calc.scholarship(3.39, 12, false));
    }

    @Test
    void scholarship_below12Credits_returns50() {
        assertEquals(50,
                calc.scholarship(3.4, 11, false));
    }

    @Test
    void scholarship_exact30_returns50() {
        assertEquals(50,
                calc.scholarship(3.0, 0, false));
    }

    @Test
    void scholarship_below30_returns0() {
        assertEquals(0,
                calc.scholarship(2.99, 20, false));
    }

    @Test
    void scholarship_minimumInputs() {
        assertEquals(0,
                calc.scholarship(0.0, 0, false));
    }

    @Test
    void scholarship_maximumGpa() {
        assertEquals(100,
                calc.scholarship(4.0, 15, false));
    }

    @Test
    void scholarship_negativeGpa_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(-0.01, 15, false));
    }

    @Test
    void scholarship_aboveMaximumGpa_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.01, 15, false));
    }

    @Test
    void scholarship_negativeCredits_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.8, -1, false));
    }

    @Test
    void scholarship_violationOverridesAllRules() {
        assertEquals(0, calc.scholarship(3.8, 15, true));
        assertEquals(0, calc.scholarship(3.4, 12, true));
        assertEquals(0, calc.scholarship(3.0, 0, true));
    }

}
