import java.util.Scanner;

public class greetings {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a name:");
        String Name = input.nextLine();
        System.out.println("Hii " +Name+" Congratulations for your Job");
    }
}
