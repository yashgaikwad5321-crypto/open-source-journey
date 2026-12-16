import java.util.Scanner;

public class Distbtw2Dpoints {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter x1: ");
        float x1 = in.nextFloat();
        System.out.print("Enter x2: ");
        float x2 = in.nextFloat();
        System.out.print("Enter y1: ");
        float y1 = in.nextFloat();
        System.out.print("Enter y2: ");
        float y2 = in.nextFloat();

        double distance = Math.sqrt(
                Math.pow(y1 - x1 , 2) +
                Math.pow(y2 - x2 , 2)
        );
        System.out.println("Distance is: " +distance);
    }
}
