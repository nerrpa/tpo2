public class Logarifm {

    public static double ln(double x, double eps) {
        if (x <= 0 || Double.isNaN(x) || Double.isInfinite(x)) {
            return Double.NaN;
        }

        double t = (x - 1) / (x + 1);
        double term = t;
        double result = 0;
        int n = 1;

        while (Math.abs(term) > eps) {
            result += term / n;
            term *= t * t;
            n += 2;
        }

        return 2 * result;
    }

    private static double log(double x, double base, double eps) {
        if (x <= 0 || base <= 0 || base == 1) {
            return Double.NaN;
        }

        return ln(x, eps) / ln(base, eps);
    }

    public static double log2(double x, double eps) {
        return log(x, 2, eps);
    }

    public static double log3(double x, double eps) {
        return log(x, 3, eps);
    }

    public static double log5(double x, double eps) {
        return log(x, 5, eps);
    }

    public static double log10(double x, double eps) {
        return log(x, 10, eps);
    }

    public static double eval(double x, double eps) {
        if (x <= 0) {
            return Double.NaN;
        }

        double ln = ln(x, eps);
        double log2 = log2(x, eps);
        double log3 = log3(x, eps);
        double log5 = log5(x, eps);
        double log10 = log10(x, eps);

        double denominator = log5 + log10;
        if (denominator == 0) {
            return Double.NaN;
        }

        return ((((log2 - log3) + log3) / denominator) + log5) * ln;
    }

    public static double mathEval(double x, double eps) {
        if (x <= 0 || x == 1.0) {
            return Double.NaN;
        }

        double log2 = Math.log(x) / Math.log(2);
        double log3 = Math.log(x) / Math.log(3);
        double log5 = Math.log(x) / Math.log(5);
        double log10 = Math.log(x) / Math.log(10);

        double denominator = log5 + log10;
        if (denominator == 0) {
            return Double.NaN;
        }

        return ((((log2 - log3) + log3) / denominator) + log5) * Math.log(x);
    }
}