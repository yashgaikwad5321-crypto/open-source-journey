import java.util.Scanner;

public class Areatriangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter height of triangle: ");
        int H = in.nextInt();
        System.out.print("Enter base of triangle: ");
        int B = in.nextInt();
        Float result = 0.5f * H * B ;
        System.out.println("Area of triangle: " + result);
    }
}
