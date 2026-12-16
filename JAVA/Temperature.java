import java.util.Scanner;

public class Temperature {

    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temp in C: ");
        float tempC = input.nextFloat();

        float tempF = (tempC * 9/5) + 32;
        System.out.println("After convert in F: " +tempF);

    }
}
