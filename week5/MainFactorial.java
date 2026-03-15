import java.util.Scanner;

public class MainFactorial {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Input a number: ");
        int num = input.nextInt();

        Factorial fk = new Factorial();
        System.out.println("The factorial of "+num+" using BF : "+fk.FactorialBF(num));
        System.out.println("The factorial of "+num+" using DC : "+fk.FactorialDC(num));
    }
}
