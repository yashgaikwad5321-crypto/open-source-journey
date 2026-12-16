import java.util.Scanner;

public class TypeCasting {
    static void main() {
        Scanner input = new Scanner(System.in);
//        float num = input.nextFloat();
//        int num1 = input.nextInt();
//        System.out.println(num);

         // Typecasting
//        int num = (int)(45.53);
//        System.out.println(num);

        // automatic type promotion and expression
//        int a = 257;
//        byte b = (byte)(a); // 257 % 256 = 1
//        System.out.println(b);

//        byte a = 40;
//        byte b = 50;
//        byte c = 100;
//        int d = (a * b) / c ;
//
//        System.out.println(d);

//        int number ='A';
//        System.out.println(number); // it gives ASCII value

        int i = 45;
        float f = 34.56f;
        char s = 'a';
        byte b = 34;
        short c = 2093;
        double d = 345.45687;
        double result = (i * d) + (s / b) - (s - f);
        // int + float - double = double // Here which one is biggest value it convert in it
        System.out.println((i * d) +" "+ (s / b) +" "+- (s - f));
        System.out.println(result);



    }
}
