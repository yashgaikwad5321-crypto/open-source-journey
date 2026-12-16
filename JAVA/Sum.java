import java.util.Scanner;

public class Sum {
    public static void main() {
        Scanner input  = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = input.nextInt();
        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        int Sum = num1 + num2;
        System.out.println("sum is: " + Sum);
    }
}
