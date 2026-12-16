import java.util.Scanner;

public class Volumeprism {
    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        System.out.print("Enter base area of prism: ");
        int B = in.nextInt();
        System.out.print("Enter height of prism: ");
        int H = in.nextInt();
        int result = B * H;
        System.out.println("Volume of prism: " +result);

    }
}
