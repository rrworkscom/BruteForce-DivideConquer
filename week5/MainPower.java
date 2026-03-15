import java.util.Scanner;

public class MainPower {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Input elemen number: ");
        int elemen = input.nextInt();

        Power[] png = new Power[elemen];
        for(int i = 0; i < elemen; i++) {
            System.out.print("Input for  base number #"+(i + 1)+": ");
            int basis = input.nextInt();
            System.out.print("Input exponent for "+(i + 1)+"th element: ");
            int exp = input.nextInt();
            png[i] = new Power(basis, exp);
        }

        System.out.println("POWER RESULT USING BRUTE FORCE: ");
        for (Power p : png) {
            System.out.println(p.baseNUmber+"^"+p.exponent+": "+p.powerBF());
        }
        System.out.println("POWER RESULT USING DIVIDE AND CONQUER: ");
        for (Power p : png) {
            System.out.println(p.baseNUmber+"^"+p.exponent+": "+p.powerDC(p.baseNUmber, p.exponent));
        }
    }
}
