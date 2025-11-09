package ict._21;

public class MainClass {
    public static void main(String[] args) {
        SumClass sum = SumClass.getInstance();
        DivisorMultipleClass dm = DivisorMultipleClass.getInstance();
        NumberConversionClass nc = NumberConversionClass.getInstance();
        CustomPrintClass a = CustomPrintClass.getInstance();

        a.pr("=== ICT 21 Demo ===");
        a.pr();

        a.pr("Sum (1 + 0.9 + ... + 0.1) = " + sum.sumDescending());
        a.pr();

        int x = 48, y = 18;
        a.pr("GCD(" + x + ", " + y + ") = " + dm.gcd(x, y));
        a.pr("LCM(" + x + ", " + y + ") = " + dm.lcm(x, y));
        a.pr();

        int num = 255;
        String bin = nc.decToBin(num);
        String hex = nc.decToHex(num);
        String oct = nc.decToOct(num);

        a.pr("Decimal: " + num);
        a.pr("Binary : " + bin);
        a.pr("Hex    : " + hex);
        a.pr("Octal  : " + oct);
        a.pr();

        a.pr("Back to Decimal:");
        a.pr("  from Binary: " + nc.binToDec(bin));
        a.pr("  from Hex   : " + nc.hexToDec(hex));
        a.pr("  from Octal : " + nc.octToDec(oct));
        a.pr();

        a.pr("=== End of Demo ===");
    }
}