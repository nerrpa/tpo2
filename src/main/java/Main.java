import java.io.File;

public class Main {
  public static void main(String[] args) throws Exception {
    String dir = "./build/out/";

    File nd = new File(dir);
    if (!nd.exists()) nd.mkdir();

    double start = 0.0, end = 30.0, step = 0.13, eps = 0.0001;
    char delim = ',';

    CSVout.write(dir + "sin.csv", delim, Sinus::sin, start, end, step, eps);
    CSVout.write(dir + "cos.csv", delim, Sinus::cos, start, end, step, eps);
    CSVout.write(dir + "tan.csv", delim, Sinus::tan, start, end, step, eps);
    CSVout.write(dir + "cot.csv", delim, Sinus::cot, start, end, step, eps);
    CSVout.write(dir + "sec.csv", delim, Sinus::sec, start, end, step, eps);

    CSVout.write(dir + "ln.csv",    delim, Logarifm::ln, start, end, step, eps);
    CSVout.write(dir + "log2.csv",  delim, Logarifm::log2, start, end, step, eps);
    CSVout.write(dir + "log3.csv",  delim, Logarifm::log3, start, end, step, eps);
    CSVout.write(dir + "log5.csv",  delim, Logarifm::log5, start, end, step, eps);
    CSVout.write(dir + "log10.csv", delim, Logarifm::log10, start, end, step, eps);

    start = -10.0; end = 10.0; step = 0.5;
    CSVout.write(dir + "eval.csv", delim, Solution::eval, start, end, step, eps);
    CSVout.write(dir + "math.csv", delim, Solution::mathEval, start, end, step, eps);
  }
}
