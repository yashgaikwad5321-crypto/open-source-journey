import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter product price: ");
        int price = in.nextInt();
        float discount= 0;
        if(price <= 0){
            System.out.println("Invalid choice");
            return;
        }
        if(price <= 1000){
            discount = price *0.1f;
           System.out.println("Discount is: "+discount);
        }else if(price <= 2000) {
            discount = price * 0.15f;
            System.out.println("Discount is: "+discount);
        } else if(price <= 5000) {
            discount = price * 0.25f;
            System.out.println("Discount is: "+discount);
        }else {
            discount = price * 0.3f;
            System.out.println("Discount is: "+discount);
        }
        float Total = price - discount;
        System.out.println("Total Bill is: "+Total);

    }
}
