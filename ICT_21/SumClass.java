package ict._21;

public class SumClass {
    private static final SumClass instance = new SumClass();

    private SumClass() {}

    public static SumClass getInstance() {
        return instance;
    }

    // 1 + 0.9 + 0.8 + ... + 0.1
    public double sumDescending() {
        double sum = 0.0;
        for (double i = 1.0; i >= 0.1; i -= 0.1) {
            sum += i;
        }
        return sum;
    }
}