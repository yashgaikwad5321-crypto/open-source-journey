import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        /*
        syntax for loops:
        for(initialisation; condition; increament/decrement){
          //body
          }
         */
        // print numbers from 0 to 5
        /*for(int i = 0 ; i <= 5; i++){
            System.out.println(i);
        }*/
        // print numbers from 1 to n
        /*Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 0; i < n; i++) {
           // System.out.print(i + " ");
            System.out.println("Hello world");
        }*/
        // while loop
        /*
        syntax:
           while(condition){
           // body
           }
         */
        // print numbers from 0 to 5
        /*int i = 0;
        while (i<=5){
            System.out.println(i);
            i++; // i += 1;
        }*/
        // print numbers from 1 to n
        /*Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int i = 0;
        while ( i < n) {
           // System.out.print(i + " ");
            System.out.println("Hello world");
            i += 1;
        }*/
        // do while loop
        /*
        syntax:
        do{
           //body
         while(){
           //body
           }
         */

        int num = 1;
        do {
            System.out.println(num);
            num++;
        }while(num <= 5);


    }
}
