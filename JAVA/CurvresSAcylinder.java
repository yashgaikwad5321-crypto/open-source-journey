import java.util.Scanner;

public class CurvresSAcylinder {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float pi = 3.14f;
        System.out.print("Enter the radius of cylinder: ");
        int r = in.nextInt();
        System.out.print("Enter the height of cylinder: ");
        int h = in.nextInt();
        Float result = 2 * pi * r * h;
        System.out.println("Curved surface area of cylinder: "+ result);

    }
}
