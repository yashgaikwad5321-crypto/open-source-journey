import java.util.Scanner;

public class Electricitybill{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter units: ");
        int units = in.nextInt();
        int Bill;

        if(units <= 100){
            Bill = units * 5;
        } else if (units <= 200 ) {
            Bill = units * 7;
        } else if (units <= 500 ) {
            Bill = units * 10;
        }else {
            Bill = units * 12;
        }
        System.out.println("Electricity Bill = Rs."+Bill);

    }
}
