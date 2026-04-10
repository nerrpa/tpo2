public class Solution {
  public static double eval(double x, double eps) {
    if (x <= 0.0) {
      double checkConstr = x * 2 / Math.PI;
      if (Math.abs(Math.floor(checkConstr) - checkConstr) <= eps) {
        System.err.println("при x <= 0, должен быть x != k * Math.PI / 2, где k - целое");
        return Double.NaN;
      }
      return Sinus.eval(x, eps);
    }
    else {
      if (x == 1.0) {
        System.err.println("при x > 0, должен быть x != 1");
        return Double.NaN;
      }
      return Logarifm.eval(x, eps);
    }
  }

  public static double mathEval(double x, double eps) {
    if (x <= 0) return Sinus.mathEval(x, eps);
    else return Logarifm.mathEval(x, eps);
  }
}
