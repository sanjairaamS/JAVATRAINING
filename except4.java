import java.util.Scanner;
public class except4 {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter salary:");
       int salary = sc.nextInt();
       System.out.println("Bonus:");
       int bonus = sc.nextInt();

       if(salary>=0&& bonus>=0){
        try {
            int finalsalary = salary + bonus;
            System.out.println("total salary ="+finalsalary);
            }
            catch(Exception e){
                System.out.println("Invalid");
            }
       }
       else{
        System.out.println("value cannot be zero");
       }
   }   
}
