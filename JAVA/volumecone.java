import java.util.Scanner;

public class volumecone {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float C = 0.33f;
        Float pi = 3.14f;
        System.out.print("Enter radius of cone: ");
        int r = in.nextInt();
        System.out.print("Enter height of cone: ");
        int h = in.nextInt();
        double result = C * pi * r * r * h ;
        System.out.println("volume of cone: " +result);

    }
}
