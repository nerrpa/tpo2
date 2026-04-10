import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class LogarifmTest {

    //натуральный
    @ParameterizedTest
    @ValueSource(doubles = {0.5, 1.0, 2.0, 5.0, 10.0})
    void testLn(double x) {
        double eps = 1e-6;
        double expected = Math.log(x);
        double actual = Logarifm.ln(x, eps);

        assertEquals(expected, actual, 0.01);
    }

    //разные основания
    @ParameterizedTest
    @ValueSource(doubles = {0.5, 2.0, 5.0, 10.0})
    void testLogBases(double x) {
        double eps = 1e-6;

        assertEquals(Math.log(x) / Math.log(2), Logarifm.log2(x, eps), 0.01);
        assertEquals(Math.log(x) / Math.log(3), Logarifm.log3(x, eps), 0.01);
        assertEquals(Math.log(x) / Math.log(5), Logarifm.log5(x, eps), 0.01);
        assertEquals(Math.log(x) / Math.log(10), Logarifm.log10(x, eps), 0.01);
    }

    //вся формула
    @ParameterizedTest
    @ValueSource(doubles = {0.5, 2.0, 5.0, 10.0})
    void testEval(double x) {
        double eps = 1e-6;

        double expected = Logarifm.mathEval(x, eps);
        double actual = Logarifm.eval(x, eps);

        assertEquals(expected, actual, 0.01);
    }

    //недопустимые значения
    @Test
    void testInvalidValues() {
        double eps = 1e-6;

        assertTrue(Double.isNaN(Logarifm.ln(-1, eps)));
        assertTrue(Double.isNaN(Logarifm.ln(0, eps)));

        assertTrue(Double.isNaN(Logarifm.eval(-1, eps)));
        assertTrue(Double.isNaN(Logarifm.eval(0, eps)));
        assertTrue(Double.isNaN(Logarifm.eval(1, eps))); // особая точка
    }

    //около 1
    @ParameterizedTest
    @ValueSource(doubles = {0.9, 0.99, 1.01, 1.1})
    void testNearOne(double x) {
        double eps = 1e-6;

        double expected = Math.log(x);
        double actual = Logarifm.ln(x, eps);

        assertEquals(expected, actual, 0.01);
    }

    //специальные значения
    @Test
    void testSpecialValues() {
        double eps = 1e-6;

        assertTrue(Double.isNaN(Logarifm.ln(Double.NaN, eps)));
        assertTrue(Double.isNaN(Logarifm.ln(Double.POSITIVE_INFINITY, eps)));
        assertTrue(Double.isNaN(Logarifm.ln(Double.NEGATIVE_INFINITY, eps)));
    }
}