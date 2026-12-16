import java.util.Scanner;

public class sumdigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0;
        int n;
        System.out.print("Enter a number: ");
        n = in.nextInt();
        while(n != 0){
             sum = sum + n;
            System.out.print("Enter a number: ");
             n = in.nextInt();
        }
        System.out.println("sum is: " +sum);
    }
}
