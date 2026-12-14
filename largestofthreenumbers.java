import java.util.Scanner;
public class largestofthreenumbers {
    public static void main(String[]args){
        Scanner Sc= new Scanner(System.in);
        System.out.println("enter number a:");
        int a= Sc.nextInt();
        System.out.println("enter number b:");
        int b= Sc.nextInt();
        System.out.println("enter number c:");
        int c= Sc.nextInt();
        if (b>a){
            if (b>c){
                System.out.println("b is largest");
            }
            else{
                System.out.println("c is largest");
            }
        }
        else{
            if (a>c){
                System.out.println("a is largest");
            }
            else{
                System.out.println("c is largest");
            }
        }

    }
    
}
