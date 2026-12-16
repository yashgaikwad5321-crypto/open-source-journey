import java.util.Scanner;

public class Substractproduct {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = in.nextInt();
        int sum = 0;
        int product = 1;
        while(n > 0){
            int digit  = n % 10;
            product = product * digit;
            sum = sum + digit;
            n = n / 10 ;
        }
        System.out.println(product - sum);

    }
}
