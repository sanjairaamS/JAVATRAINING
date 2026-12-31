import java.util.Scanner;

public class except6 {
    static void divide(int a,int b) throws Exception{
        if(b==0){
            throw new Exception("Not divisible");
        }
        System.out.println(a/b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value for a:");
        int a = sc.nextInt();
        System.out.println("Enter value for b:");
        int b = sc.nextInt();

        try {
             divide(a,b);   
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
}
