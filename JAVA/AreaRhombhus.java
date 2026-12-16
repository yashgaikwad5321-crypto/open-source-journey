import java.util.Scanner;

public class AreaRhombhus {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first diagonal: ");
        int dig1 = in.nextInt();
        System.out.print("Enter second diagonal: ");
        int dig2 = in.nextInt();
        double result = 0.5 * dig1 * dig2 ;
        System.out.println("Area of rhombus: " + result);

    }
}
