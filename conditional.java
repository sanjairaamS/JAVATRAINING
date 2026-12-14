import java.util.Scanner;
   public class conditional {
    public static void main(String[]args){
    Scanner Sc= new Scanner(System.in);
    System.out.print("enter a number:");
    int num= Sc.nextInt();

    String result=(num%2==0)?"even":"odd";
    System.out.println(result);
    }   
}
