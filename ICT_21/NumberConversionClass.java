package ict._21;

public class NumberConversionClass {
    private static final NumberConversionClass instance = new NumberConversionClass();

    private NumberConversionClass() {}

    public static NumberConversionClass getInstance() {
        return instance;
    }

    public String decToBin(int dec) { return Integer.toBinaryString(dec); }
    public int binToDec(String bin) { return Integer.parseInt(bin, 2); }

    public String decToHex(int dec) { return Integer.toHexString(dec).toUpperCase(); }
    public int hexToDec(String hex) { return Integer.parseInt(hex, 16); }

    public String decToOct(int dec) { return Integer.toOctalString(dec); }
    public int octToDec(String oct) { return Integer.parseInt(oct, 8); }
}