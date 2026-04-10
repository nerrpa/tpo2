import java.util.HashMap;
import java.util.Map;

public class Sinus {
  private static HashMap<Double, Double> sinTable = new HashMap<>(Map.of(
    0.0, 0.0,
    Math.PI / 6, 0.5,
    Math.PI / 4, Math.sqrt(2) / 2,
    Math.PI / 3, Math.sqrt(3) / 2,
    Math.PI / 2, 1.0
  ));

  private static HashMap<Double, Double> cosTable = new HashMap<>(Map.of(
    0.0, 1.0,
    Math.PI / 6, Math.sqrt(3) / 2,
    Math.PI / 4, Math.sqrt(2) / 2,
    Math.PI / 3, 0.5,
    Math.PI / 2, 0.0
  ));

  private static HashMap<Double, Double> tanTable = new HashMap<>(Map.of(
    0.0, 0.0,
    Math.PI / 6, 1 / Math.sqrt(3),
    Math.PI / 4, 1.0,
    Math.PI / 3, Math.sqrt(3),
    Math.PI / 2, Double.POSITIVE_INFINITY
  ));

    private static HashMap<Double, Double> cotTable = new HashMap<>(Map.of(
    0.0, Double.POSITIVE_INFINITY,
    Math.PI / 6, Math.sqrt(3),
    Math.PI / 4, 1.0,
    Math.PI / 3, 1 / Math.sqrt(3),
    Math.PI / 2, 0.0
  ));

  private static HashMap<Double, Double> secTable = new HashMap<>(Map.of(
    0.0, 1.0,
    Math.PI / 6, 2 / Math.sqrt(3),
    Math.PI / 4, Math.sqrt(2),
    Math.PI / 3, 2.0,
    Math.PI / 2, Double.POSITIVE_INFINITY
  ));

  private static DoubleOrNull getTableValue(double X, HashMap<Double, Double> table, int func) {
    double x = X % (2 * Math.PI);
    var ans = new DoubleOrNull();
    if (0 <= x && x <= Math.PI / 2) {
      var val = table.get(x);
      if (val != null) {
        ans.value = val;
        ans.isNotNull = true;
      }
    }
    if (Math.PI / 2 < x && x <= Math.PI) {
      var val = table.get(x);
      if (val != null) {
        ans.value = func == 0 ? val : -val;
        ans.isNotNull = true;
      }
    }
    if (Math.PI < x && x <= 3 * Math.PI / 2) {
      var val = table.get(x);
      if (val != null) {
        ans.value = (func == 2 || func == 3) ? val : -val;
        ans.isNotNull = true;
      }
    }
    if (3 * Math.PI / 2 < x && x <= 2 * Math.PI) {
      var val = table.get(x);
      if (val != null) {
        ans.value = (func == 1 || func == 4) ? val : -val;
        ans.isNotNull = true;
      }
    }

    return ans;
  }

  public static double sin(double X, double eps) {
    var tabled = getTableValue(X, sinTable, 0);
    if (tabled.isNotNull) return tabled.value;

    double x = (X + Math.PI) % (2 * Math.PI) - Math.PI;  
    double ans = x;
    double chlen = x;
    int n = 1;
    while (Math.abs(chlen) > eps) {
      chlen = -chlen * x * x / (2 * n * (2 * n + 1));
      ans += chlen;
      n++;
    }
    return Math.abs(ans) <= eps ? 0.0 : (1 - ans <= eps ? 1.0 : (Math.abs(- 1 - ans) <= eps ? -1.0 : ans));
  }

  public static double cos(double X, double eps) {
    var tabled = getTableValue(X, cosTable, 1);
    if (tabled.isNotNull) return tabled.value;

    double x = (X + Math.PI) % (2 * Math.PI) - Math.PI;  
    double ans = Math.sqrt(1 - sin(x, eps) * sin(x, eps));
    return -Math.PI / 2 <= x && x <= Math.PI / 2 ? ans : -ans;
  }

  public static double tan(double x, double eps) {
    var tabled = getTableValue(x, tanTable,2);
    if (tabled.isNotNull) return tabled.value;
    
    double cos = cos(x, eps);
    if (cos == 0) return Double.POSITIVE_INFINITY;
    else return sin(x, eps) / cos;
  }

  public static double cot(double x, double eps) {
    var tabled = getTableValue(x, cotTable, 3);
    if (tabled.isNotNull) return tabled.value;

    double tan = tan(x, eps);
    if (tan == 0.0) return Double.POSITIVE_INFINITY;
    else return 1 / tan;
  }

  public static double sec(double x, double eps) {
    var tabled = getTableValue(x, secTable, 4);
    if (tabled.isNotNull) return tabled.value;

    double cos = cos(x, eps);
    if (cos == 0) return Double.POSITIVE_INFINITY;
    else return 1 / cos;
  }

  public static double eval(double x, double eps) {
    return Math.pow(Math.pow(Math.pow(tan(x, eps), 3) - sec(x, eps), 3) * sec(x, eps) * cos(x, eps) * (cot(x, eps) + sin(x, eps)), 2);
  }

  public static double mathEval(double x, double eps) {
    double sec = Math.cos(x) == 0.0 ? Double.POSITIVE_INFINITY : 1 / Math.cos(x);
    double cot = Math.tan(x) == 0.0 ? Double.POSITIVE_INFINITY : 1 / Math.tan(x);
    return Math.pow(Math.pow(Math.pow(Math.tan(x), 3) - sec, 3) * sec * Math.cos(x) * (cot + Math.sin(x)), 2);
  }
}

class DoubleOrNull {
  double value;
  boolean isNotNull = false;
}

/**
 1) tan = sin / cos
 cos != 0 => x != Math.PI / 2 + Math.PI * k , k - Integer
 
 2) sec = 1 / cos 
 cos != 0 => same shit

 3) cot = cos / sin
 sin != 0 => x != Math.PI * k, k - Integer

 ОДЗ: x != k * Math.PI / 2 , k - Integer

 cos зависит от sin
 tan зависит от sin и cos
 cot зависит от tan
 sec зависит от cos
*/