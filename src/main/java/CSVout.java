import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.function.BiFunction;

public class CSVout {
  public static void write(String path, char delim, BiFunction<Double, Double, Double> f, double start, double end, double step, double eps) throws IOException {
    var writer = new BufferedWriter(new FileWriter(path));

    double x = start;
    while (x < end) {
      writer.write(Double.toString(x) + delim + Double.toString(f.apply(x, eps)) + "\n");
      x += step;
    }

    writer.close();
  }
}
