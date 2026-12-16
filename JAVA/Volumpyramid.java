import java.util.Scanner;

public class Volumpyramid {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Float C = 0.33f;
        System.out.print("Enter base area of pyramid: ");
        int B = in.nextInt();
        System.out.print("Enter height of pyramid: ");
        int H = in.nextInt();
        Float result = C * B * H;
        System.out.println("Volume of pyramid is : " +result);

    }
}
