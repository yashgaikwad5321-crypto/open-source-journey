import java.util.Scanner;

public class operators {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = input.nextInt();
        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.println("Enter operatot (+,-,*,/)");
        char operator = input.next().charAt(0);

        if(operator == '+'){
        System.out.println("Sum is:" +( num1 + num2 ));}

        if(operator == '-') {
        System.out.println("subtraction is:" +(num1 - num2) );}

        if(operator == '*' ){
        System.out.println("Multiplication is:  "+(num1 * num2) );}

        if(operator == '/'){
        System.out.println("Division is : "+(num1 / (double)num2));}

    }
}
