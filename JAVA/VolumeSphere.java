import java.util.Scanner;

public class VolumeSphere {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float C = 1.33f;
        Float pi = 3.14f;
        System.out.print("Enter the radius of sphere: ");
        int r = in.nextInt();
        Float result = C * pi * r * r * r ;
        System.out.println("Volume of sphere: " +result);

    }
}
