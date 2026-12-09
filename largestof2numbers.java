import java.util.Scanner;
public class largestof2numbers {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        System.out.print("enter number a:");
        int num1= Sc.nextInt();
        System.out.print("enter number b:");
        int num2=Sc.nextInt();

        if(num1>num2){
            System.out.println("num1 is greater");
        }
        else{
            System.out.println("num2 is greater");
        }
    }
    
}
