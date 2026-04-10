import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.mockito.Mockito.CALLS_REAL_METHODS;

import static org.junit.jupiter.api.Assertions.*;
import org.mockito.MockedStatic;
import static org.mockito.Mockito.mockStatic;

class IntegrationTest {

    private static final double EPS = 1e-6;

    @ParameterizedTest
    @ValueSource(doubles = {0.0 , 1.0 , Math.PI / 2, 1.2})
    @DisplayName("Интеграция: cos() с моком sin()")
    void testCosWithMockedSin(double x) {
        try (MockedStatic<Sinus> mockedSin = mockStatic(Sinus.class, CALLS_REAL_METHODS)) {
            double mockSinValue = Math.sin(x);
            mockedSin.when(() -> Sinus.sin(x, EPS)).thenReturn(mockSinValue);

            double result = Sinus.cos(x, EPS);
            double expected = Math.sqrt(1 - mockSinValue * mockSinValue);
            assertEquals(expected, result, EPS);
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0 , 1.0, 1.2})
    @DisplayName("Интеграция: tan() с моками sin и cos")
    void testTanWithMocks(double x) {
        try (MockedStatic<Sinus> mocked = mockStatic(Sinus.class, CALLS_REAL_METHODS)) {
            double mockSin = Math.sin(x);
            double mockCos = Math.cos(x);
            mocked.when(() -> Sinus.sin(x, EPS)).thenReturn(mockSin);
            mocked.when(() -> Sinus.cos(x, EPS)).thenReturn(mockCos);

            assertEquals(mockSin / mockCos, Sinus.tan(x, EPS), EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: cot() с моком tan")
    void testCotWithMockedTan() {
        try (MockedStatic<Sinus> mocked = mockStatic(Sinus.class, CALLS_REAL_METHODS)) {
            double x = 0.5;
            double mockTan = 0.5463024898437905;
            mocked.when(() -> Sinus.tan(x, EPS)).thenReturn(mockTan);

            assertEquals(1.0 / mockTan, Sinus.cot(x, EPS), EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: sec() с моком cos")
    void testSecWithMockedCos() {
        try (MockedStatic<Sinus> mocked = mockStatic(Sinus.class, CALLS_REAL_METHODS)) {
            double x = 0.5;
            double mockCos = 0.8775825618903728;
            mocked.when(() -> Sinus.cos(x, EPS)).thenReturn(mockCos);

            assertEquals(1.0 / mockCos, Sinus.sec(x, EPS), EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: Sinus.eval() с моками tan, sec, cos, cot, sin")
    void testSinusEvalWithMocks() {
        try (MockedStatic<Sinus> mocked = mockStatic(Sinus.class, CALLS_REAL_METHODS)) {
            double x = 0.8;
            double mockTan = 1.029638557050364;
            double mockSec = 1.435397618130669;
            double mockCos = 0.6967067093471654;
            double mockCot = 0.9712127308918526;
            double mockSin = 0.7173560908995228;

            mocked.when(() -> Sinus.tan(x, EPS)).thenReturn(mockTan);
            mocked.when(() -> Sinus.sec(x, EPS)).thenReturn(mockSec);
            mocked.when(() -> Sinus.cos(x, EPS)).thenReturn(mockCos);
            mocked.when(() -> Sinus.cot(x, EPS)).thenReturn(mockCot);
            mocked.when(() -> Sinus.sin(x, EPS)).thenReturn(mockSin);

            double result = Sinus.eval(x, EPS);
            double expected = Math.pow(
                    Math.pow(Math.pow(mockTan, 3) - mockSec, 3) * mockSec * mockCos * (mockCot + mockSin),
                    2
            );
            assertEquals(expected, result, EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: log2() с моком ln")
    void testLog2WithMockedLn() {
        try (MockedStatic<Logarifm> mocked = mockStatic(Logarifm.class, CALLS_REAL_METHODS)) {
            double x = 4.0;
            double mockLnX = 1.3862943611198906;
            double mockLn2 = 0.6931471805599453;
            mocked.when(() -> Logarifm.ln(x, EPS)).thenReturn(mockLnX);
            mocked.when(() -> Logarifm.ln(2.0, EPS)).thenReturn(mockLn2);

            assertEquals(mockLnX / mockLn2, Logarifm.log2(x, EPS), EPS);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "3, 1.0986122886681098, 1.0986122886681098",
            "5, 1.6094379124341003, 1.6094379124341003"
    })
    @DisplayName("Интеграция: log3/log5 с моком ln")
    void testOtherLogsWithMockedLn(double base, double mockLnBase, double mockLnX) {
        try (MockedStatic<Logarifm> mocked = mockStatic(Logarifm.class, CALLS_REAL_METHODS)) {
            double x = base;
            mocked.when(() -> Logarifm.ln(x, EPS)).thenReturn(mockLnX);
            mocked.when(() -> Logarifm.ln(base, EPS)).thenReturn(mockLnBase);

            if (base == 3) {
                assertEquals(mockLnX / mockLnBase, Logarifm.log3(x, EPS), EPS);
            } else if (base == 5) {
                assertEquals(mockLnX / mockLnBase, Logarifm.log5(x, EPS), EPS);
            }
        }
    }

    @Test
    @DisplayName("Интеграция: log10() с моком ln")
    void testLog10WithMockedLn() {
        try (MockedStatic<Logarifm> mocked = mockStatic(Logarifm.class, CALLS_REAL_METHODS)) {
            double x = 100.0;
            double mockLn100 = 4.605170185988092;
            double mockLn10 = 2.302585092994046;
            mocked.when(() -> Logarifm.ln(x, EPS)).thenReturn(mockLn100);
            mocked.when(() -> Logarifm.ln(10.0, EPS)).thenReturn(mockLn10);

            assertEquals(mockLn100 / mockLn10, Logarifm.log10(x, EPS), EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: Logarifm.eval() с моками log2, log3, log5, log10, ln")
    void testLogEvalWithMocks() {
        try (MockedStatic<Logarifm> mocked = mockStatic(Logarifm.class, CALLS_REAL_METHODS)) {
            double x = 8.0;
            double mockLog2 = Math.log(x) / Math.log(2);
            double mockLog3 = Math.log(x) / Math.log(3);
            double mockLog5 = Math.log(x) / Math.log(5);
            double mockLog10 = Math.log10(x);
            double mockLn = Math.log(x);

            mocked.when(() -> Logarifm.log2(x, EPS)).thenReturn(mockLog2);
            mocked.when(() -> Logarifm.log3(x, EPS)).thenReturn(mockLog3);
            mocked.when(() -> Logarifm.log5(x, EPS)).thenReturn(mockLog5);
            mocked.when(() -> Logarifm.log10(x, EPS)).thenReturn(mockLog10);
            mocked.when(() -> Logarifm.ln(x, EPS)).thenReturn(mockLn);

            double result = Logarifm.eval(x, EPS);
            double expected = (((mockLog2 - mockLog3) + mockLog3) / (mockLog5 + mockLog10) + mockLog5) * mockLn;
            assertEquals(expected, result, EPS);
        }
    }

    @Test
    @DisplayName("Интеграция: Solution.eval() выбор ветки с моками eval")
    void testSolutionEvalBranchingWithMocks() {
        try (MockedStatic<Sinus> mockedSinus = mockStatic(Sinus.class, CALLS_REAL_METHODS);
             MockedStatic<Logarifm> mockedLog = mockStatic(Logarifm.class, CALLS_REAL_METHODS)) {

            double xNeg = -2.0;
            double xPos = 5.0;
            double mockSinusEval = 42.0;
            double mockLogEval = 3.14;

            mockedSinus.when(() -> Sinus.eval(xNeg, EPS)).thenReturn(mockSinusEval);
            mockedLog.when(() -> Logarifm.eval(xPos, EPS)).thenReturn(mockLogEval);

            assertEquals(mockSinusEval, Solution.eval(xNeg, EPS), EPS);
            assertEquals(mockLogEval, Solution.eval(xPos, EPS), EPS);

        }
    }

    @Test
    @DisplayName("Особые точки Solution.eval (x=1 и x=π/2)")
    void testSolutionEvalSpecialPoints() {
        assertTrue(Double.isNaN(Solution.eval(1.0, EPS)));
        double result = Solution.eval(-Math.PI / 2, EPS);
        assertTrue(Double.isInfinite(result) || Double.isNaN(result));
    }
}