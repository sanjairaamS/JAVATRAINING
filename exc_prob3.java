import java.util.Scanner;
public class exc_prob3 {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        try {
            int cost = 100;
            System.out.println("enter no of quantity");
            int q= sc.nextInt();

            if(q<=0){
                throw new IllegalArgumentException("quantity must be greater than zero");}

                else{
                    System.out.println("total amount= "+cost*q);
            }
        } 
        catch(IllegalArgumentException e ){
            System.out.println(e.getMessage());
        }
     }    
}
