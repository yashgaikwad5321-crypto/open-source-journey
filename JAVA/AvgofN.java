import java.util.Scanner;

public class AvgofN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = in.nextInt();
        int total = 0;
        for (int i = 1; i <= n;i++){
            total = total + i;
        }
        double avg = (double)total / n;
        System.out.println("avg is: "+avg);
    }
    }

