import java.util.Map;

public class LogarifmStub {

    private static final Map<Double, Double> table = Map.of(
            0.5, Logarifm.mathEval(0.5, 1e-6),
            2.0, Logarifm.mathEval(2.0, 1e-6),
            5.0, Logarifm.mathEval(5.0, 1e-6),
            10.0, Logarifm.mathEval(10.0, 1e-6)
    );

    public static double eval(double x, double eps) {
        if (x <= 0 || x == 1.0) {
            return Double.NaN;
        }

        return table.getOrDefault(x, Double.NaN);
    }
}