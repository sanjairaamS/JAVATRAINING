import java.util.*;
public class collect4 {
    public static void main(String[] args) {
        ArrayList<Integer>salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int i;
        
        System.out.print("Enter  Salary:  ");
        for(i=0;i<=4;i++){
        salary.add(sc.nextInt());}
       

       System.out.println("Salary of  Employees: "+salary);
       System.out.println("No. of salaries: "+salary.size());

       System.out.println("checking existing salary: "+salary.contains(25000));
       salary.set(1,50000);

       System.out.println("FINAL:  "+ salary);
       

    }
    
}
