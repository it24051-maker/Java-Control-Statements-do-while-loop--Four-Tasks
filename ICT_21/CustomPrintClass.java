package ict._21;

public class CustomPrintClass {
    private static final CustomPrintClass instance = new CustomPrintClass();

    private CustomPrintClass() {}

    public static CustomPrintClass getInstance() {
        return instance;
    }

    public void pr(Object obj) {
        System.out.println(obj);
    }

    public void pr() {
        System.out.println();
    }
}