package ict._21;

public class DivisorMultipleClass {
    private static final DivisorMultipleClass instance = new DivisorMultipleClass();

    private DivisorMultipleClass() {}

    public static DivisorMultipleClass getInstance() {
        return instance;
    }

    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    public int lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a * b) / gcd(a, b);
    }
}