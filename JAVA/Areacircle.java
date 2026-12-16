import java.util.Scanner;

public class Areacircle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float pi = 3.14f;
        System.out.print("Enter a radius of circle: ");
        int r = in.nextInt();
        float result = pi * r * r ;
        System.out.println("Area of circle is: " +result);
    }
}
