import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LogarifmStubTest {

    @Test
    void testStubValues() {
        double eps = 1e-6;

        assertEquals(Logarifm.mathEval(0.5, eps), LogarifmStub.eval(0.5, eps), 1e-9);
        assertEquals(Logarifm.mathEval(2.0, eps), LogarifmStub.eval(2.0, eps), 1e-9);
        assertEquals(Logarifm.mathEval(5.0, eps), LogarifmStub.eval(5.0, eps), 1e-9);
        assertEquals(Logarifm.mathEval(10.0, eps), LogarifmStub.eval(10.0, eps), 1e-9);
    }

    @Test
    void testInvalidValues() {
        double eps = 1e-6;

        assertTrue(Double.isNaN(LogarifmStub.eval(-1.0, eps)));
        assertTrue(Double.isNaN(LogarifmStub.eval(0.0, eps)));
        assertTrue(Double.isNaN(LogarifmStub.eval(1.0, eps)));
    }
}