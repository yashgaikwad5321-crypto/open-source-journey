import java.util.Scanner;

public class AreaequilaterialT {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float C = 0.433f;
        System.out.print("Enter the side of equilateral triangle: ");
        int a = in.nextInt();
        Float result = C * a * a ;
        System.out.println("Area of equilateral triangle: " +result);

    }
}
