import java.util.Scanner;

public class TotalSAofcube {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter side of cube: ");
        int a = in.nextInt();
        int result = 6 * a * a ;
        System.out.println("Total surface area of cube is: "+result);

    }
}
