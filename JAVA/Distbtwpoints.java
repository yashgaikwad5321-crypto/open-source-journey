import java.util.Scanner;

public class Distbtwpoints {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int fixedpoint = 0;
        System.out.print("Enter first point: ");
        float p1 = in.nextFloat();
        System.out.print("Enter second point: ");
        float p2 = in.nextFloat();

        float distance = p1 - p2;
        System.out.println("Distance is: "+ Math.abs(distance));

    }
}
