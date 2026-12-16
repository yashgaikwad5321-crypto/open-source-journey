import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int first = 0;
        int second = 1;
        System.out.print("Enter fibonacci series number: ");
        int n = in.nextInt();
        int count = 0;
        while( count < n){
            System.out.print(first +" ");
            int next = first + second;
            first = second;
            second = next;
            count++;
        }
    }
}
