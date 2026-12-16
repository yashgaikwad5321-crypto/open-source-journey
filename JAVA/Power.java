import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = in.nextInt();

       double pow = Math.pow(n , 2 );

        System.out.println("Power is: "+pow);

    }
}
