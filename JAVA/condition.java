public class condition {
    public static void main(String[] args){
        /*
        if statement syntax:
        if (condition is T or F)
            //body
         */

       /* int salary = 30000;
        if(salary > 20000){
            salary = salary + 5000;
        }else{
            salary = salary + 3000;
        }*/

        // Multiple if- else
        int salary = 30000;
        if(salary < 10000){
            salary += 2000; // salary = salary + 2000
        } else if (salary  > 20000){
            salary += 4000;
        }else {
            salary += 1000;
        }

        System.out.println(salary);
    }
}
