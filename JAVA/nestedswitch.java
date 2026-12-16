import java.util.Scanner;

public class nestedswitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int EmpID = in.nextInt();
        String ch = in.next();

        switch (EmpID) {
            case 1 -> System.out.println("3845683746");
            case 2 -> System.out.println("5555555555");
            case 3 -> {
                System.out.println("111111111");

                switch (ch) {
                    case "t" -> System.out.println("kunal");
                    case "s" -> System.out.println("harry");
                    case "r" -> System.out.println("yash");
                    default -> System.out.println("Not valid name");
                }
            }
            default -> System.out.println("Not valid ID");
        }

    }
}
