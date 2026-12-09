import java.util.Scanner;
public class ifelsestatement {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age= Sc.nextInt();

        if(age>=18){
            System.out.println("eligible to vote");
        }
        else{
            System.out.println("not eligible to vote");
        }
        Sc.close();
        
    }
    
}
