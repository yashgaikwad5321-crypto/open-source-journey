import java.util.Scanner;

public class Commisionpercentage {
   public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       System.out.print("Enter scales: ");
       float scales = in.nextFloat();
       System.out.print("Enter commission: ");
       float commission = in.nextFloat();

       if(scales <= 0 || commission < 0){
           System.out.println("Invalid choice !");
           return;
       }
       double percent = (commission/scales) * 100;
       System.out.println("commission is: "+percent+"%");

    }
}
