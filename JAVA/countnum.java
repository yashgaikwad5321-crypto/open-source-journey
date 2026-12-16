import java.util.Scanner;

public class countnum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a non zero number:");
        int num = in.nextInt();
        System.out.print("Enter a number to find:");
        int r = in.nextInt();
        int count = 0;
        while(num > 0){
            long rem = num % 10;
            if(rem == r){
                count++;
            }
            num = num / 10 ; // num /= 10
        }
        System.out.println(count);

    }
}
