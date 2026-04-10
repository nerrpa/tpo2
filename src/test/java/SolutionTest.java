import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {
    private static final double EPS = 1e-6;

    @ParameterizedTest
    @CsvSource({
            "-1.0, 0.0",
            "0.5, -0.177745",
            "2.0, 2.177443",
            "3.0, 4.104172"
    })
    @DisplayName("eval: сравнение с mathEval")
    void testEvalVsMathEval(double x, double expectedIgnored) {
        double actual = Solution.eval(x, EPS);
        double expected = Solution.mathEval(x, EPS);
        assertEquals(expected, actual, 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -Math.PI/2, -Math.PI, -3*Math.PI/2, 1.0})
    @DisplayName("eval: особые точки -> NaN или бесконечность")
    void testEvalSpecialPoints(double x) {
        double result = Solution.eval(x, EPS);
        System.out.println(result);
        assertTrue(Double.isNaN(result) || Double.isInfinite(result));
    }

    @Test
    @DisplayName("Выбор ветки: x<=0")
    void testBranchNegative() {
        double x = -0.5;
        assertEquals(Sinus.eval(x, EPS), Solution.eval(x, EPS), EPS);
    }

    @Test
    @DisplayName("Выбор ветки: x>0")
    void testBranchPositive() {
        double x = 2.5;
        assertEquals(Logarifm.eval(x, EPS), Solution.eval(x, EPS), EPS);
    }
}