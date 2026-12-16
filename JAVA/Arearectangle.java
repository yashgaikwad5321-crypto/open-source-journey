import java.util.Scanner;

public class Arearectangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        int L = in.nextInt();
        System.out.print("Enter width of rectangle: ");
        int W = in.nextInt();
        int result = L * W ;
        System.out.println("Area of rectangle: " + result);

    }
}
