import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SinusTest {

    private static final double EPS = 0.000001;

    @Test
    @DisplayName("sin: табличные значения")
    void testSinTableValues() {
        assertAll(
                () -> assertEquals(0.0, Sinus.sin(0.0, EPS)),
                () -> assertEquals(0.5, Sinus.sin(Math.PI / 6, EPS)),
                () -> assertEquals(Math.sqrt(3) / 2, Sinus.sin(2 * Math.PI / 3, EPS), EPS),
                () -> assertEquals(-1.0, Sinus.sin(3 * Math.PI / 2, EPS))
        );
    }

    @ParameterizedTest
    @CsvSource({
            "1.17, 0.92075059",
            "2.73, 0.40006947",
            "4.03, -0.77606832",
            "5.98, -0.29856174"
    })
    @DisplayName("sin: без таблицы")
    void testSinNonTableValues(double angle, double expected) {
        assertEquals(expected, Sinus.sin(angle, EPS), EPS);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.1, 0.5, 1.0, 1.5, 2.0, 2.5, 3.0, 4.0, 5.0})
    @DisplayName("sin vs Math.sin")
    void testSinVsMath(double x) {
        assertEquals(Math.sin(x), Sinus.sin(x, EPS), EPS);
    }

    @Test
    @DisplayName("sin: очень маленький угол")
    void testSinVerySmall() {
        double x = 1e-10;
        assertEquals(x, Sinus.sin(x, EPS), 1e-10);
    }

    @Test
    @DisplayName("cos: табличные значения")
    void testCosTableValues() {
        assertAll(
                () -> assertEquals(1.0, Sinus.cos(0.0, EPS), EPS),
                () -> assertEquals(Math.sqrt(3) / 2, Sinus.cos(Math.PI / 6, EPS), EPS),
                () -> assertEquals(Math.sqrt(2) / 2, Sinus.cos(Math.PI / 4, EPS), EPS),
                () -> assertEquals(0.5, Sinus.cos(Math.PI / 3, EPS), EPS),
                () -> assertEquals(0.0, Sinus.cos(Math.PI / 2, EPS), EPS)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "1.17, 0.39015168",
            "2.73, -0.91648481",
            "4.03, -0.63064883",
            "5.98, 0.95439032"
    })
    @DisplayName("cos: без таблицы")
    void testCosNonTableValues(double angle, double expected) {
        assertEquals(expected, Sinus.cos(angle, EPS), EPS);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.7, 1.2, 2.3, 3.1, 4.8, 5.5})
    @DisplayName("cos vs Math.cos")
    void testCosVsMath(double x) {
        assertEquals(Math.cos(x), Sinus.cos(x, EPS), EPS);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.7, 1.2, 2.3, 3.1, 4.8, 5.5})
    @DisplayName("проверка соотношения cos(x) = sin(π/2 - x)")
    void testCosSinRelation(double x) {
        assertEquals(Math.sin(Math.PI / 2 - x), Sinus.cos(x, EPS), EPS);
    }

    @Test
    @DisplayName("tan: табличные значения")
    void testTanTableValues() {
        assertAll(
                () -> assertEquals(0.0, Sinus.tan(0.0, EPS), EPS),
                () -> assertEquals(1.0 / Math.sqrt(3), Sinus.tan(Math.PI / 6, EPS), EPS),
                () -> assertEquals(1.0, Sinus.tan(Math.PI / 4, EPS), EPS),
                () -> assertEquals(Math.sqrt(3), Sinus.tan(Math.PI / 3, EPS), EPS),
                () -> assertTrue(Double.isInfinite(Sinus.tan(Math.PI / 2, EPS)))
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.3, 0.9, 1.2, 2.0, 2.8, 3.5, 5.0})
    @DisplayName("tan vs Math.tan")
    void testTanVsMath(double x) {
        double expected = Math.tan(x);
        double actual = Sinus.tan(x, EPS);
        if (Double.isInfinite(expected)) {
            assertTrue(Double.isInfinite(actual));
        } else {
            assertEquals(expected, actual, EPS);
        }
    }

    @Test
    @DisplayName("cot: табличные значения")
    void testCotTableValues() {
        assertAll(
                () -> assertTrue(Double.isInfinite(Sinus.cot(0.0, EPS))),
                () -> assertEquals(Math.sqrt(3), Sinus.cot(Math.PI / 6, EPS), EPS),
                () -> assertEquals(1.0, Sinus.cot(Math.PI / 4, EPS), EPS),
                () -> assertEquals(1.0 / Math.sqrt(3), Sinus.cot(Math.PI / 3, EPS), EPS),
                () -> assertEquals(0.0, Sinus.cot(Math.PI / 2, EPS), EPS)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "3.141592653589793, Infinity",
            "6.283185307179586, Infinity"
    })
    @DisplayName("cot: особые точки, где sin = 0")
    void testCotSinZero(double angle, String expectedType) {
        double result = Sinus.cot(angle, EPS);
        assertTrue(Double.isInfinite(result));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.4, 0.8, 1.3, 2.2, 2.9, 3.7, 4.5, 5.2})
    @DisplayName("cot: сравнение с 1/tan (где tan не ноль)")
    void testCotVsOneOverTan(double x) {
        double tan = Sinus.tan(x, EPS);
        if (Math.abs(tan) > 1e-12) {
            assertEquals(1.0 / tan, Sinus.cot(x, EPS), EPS);
        }
    }

    @Test
    @DisplayName("sec: табличные значения")
    void testSecTableValues() {
        assertEquals(1.0, Sinus.sec(0.0, EPS), EPS);
        assertEquals(2.0 / Math.sqrt(3), Sinus.sec(Math.PI / 6, EPS), EPS);
        assertEquals(Math.sqrt(2), Sinus.sec(Math.PI / 4, EPS), EPS);
        assertEquals(2.0, Sinus.sec(Math.PI / 3, EPS), EPS);
        assertTrue(Double.isInfinite(Sinus.sec(Math.PI / 2, EPS)));
    }

    @ParameterizedTest
    @CsvSource({
            "3.141592653589793, -1.0",
            "6.283185307179586, 1.0"
    })
    @DisplayName("sec: углы, где cos = ±1")
    void testSecCosOne(double angle, double expected) {
        assertEquals(expected, Sinus.sec(angle, EPS), EPS);
    }

    @Test
    @DisplayName("sec: sec(3π/2) -> ∞")
    void testSecThreePiHalf() {
        assertTrue(Double.isInfinite(Sinus.sec(3 * Math.PI / 2, EPS)));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.6, 1.1, 1.8, 2.5, 3.2, 4.0, 5.7})
    @DisplayName("sec: сравнение с 1/cos")
    void testSecVsOneOverCos(double x) {
        double cos = Sinus.cos(x, EPS);
        if (Math.abs(cos) > 1e-12) {
            assertEquals(1.0 / cos, Sinus.sec(x, EPS), EPS);
        } else {
            assertTrue(Double.isInfinite(Sinus.sec(x, EPS)));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.1, 0.5, 0.8, 2.3, 2.9, 3.4, 4.1})
    @DisplayName("eval: сравнение с эталонной реализацией mathEval")
    void testEvalVsMathEval(double x) {
        if (Math.abs(Math.cos(x)) < 1e-12 || Math.abs(Math.sin(x)) < 1e-12) {
            return;
        }
        double expected = Sinus.mathEval(x, EPS);
        double actual = Sinus.eval(x, EPS);
        assertEquals(expected, actual, EPS * 100);
    }

    @Test
    @DisplayName("eval: значение в нуле")
    void testEvalAtZero() {
        double result = Sinus.eval(0.0, EPS);
        assertTrue(Double.isInfinite(result) || Double.isNaN(result));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.5, 0.8, 1.2, 1.7, 2.3, 2.9, 3.4, 4.1, 5.0})
    @DisplayName("sin: различные значения eps")
    void testSinEpsEffect(double x) {
        double exact = Math.sin(x);
        double epsLarge = 1e-2;
        double epsSmall = 1e-12;
        assertAll(
                () -> assertTrue(Math.abs(Sinus.sin(x, epsLarge) - exact) > 1e-6),
                () -> assertTrue(Math.abs(Sinus.sin(x, epsSmall) - exact) < 1e-10)
        );
    }

}