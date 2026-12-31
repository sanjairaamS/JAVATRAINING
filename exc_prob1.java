import java.util.Scanner;
public class exc_prob1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("toatal balance");
        int bal = sc.nextInt();
        System.out.println("Amount to withdrawal");
        int amt = sc.nextInt();

        if(amt>bal || amt<=0){
            throw new IllegalArgumentException("low balance");
        }
        
            int fin = bal-amt;
            System.out.println("final amt:"+fin);
        

    }catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
    sc.close();
}
}