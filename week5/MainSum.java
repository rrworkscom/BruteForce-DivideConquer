import java.util.Scanner;

public class MainSum {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Input element number: ");
        int element = input.nextInt();

        Sum sm = new Sum(element);
        for(int i = 0; i < element; i++) {
            System.out.print("Input for profits #"+(i+1)+": ");
            sm.profits[i] = input.nextInt();
        }

        System.out.println("Profits total using BF: " +sm.totalBF());
        System.out.println("Profits total using DC: " +sm.totalDC(sm.profits, 0, element - 1));
    }
}
