import java.util.Scanner;
public class lcm {
    public static void main(String[]args){
        Scanner Sc= new Scanner(System.in);
        System.out.print("Enter a:");
        int a= Sc.nextInt();
        System.out.print("Enter b:");
        int b= Sc.nextInt();
        int max;
        if(a>b){
            max=a;
        } else {
            max=b;
        }
        int original= max;
        while(max%a!=0 || max%b!=0){
            max+=original;

        }
        System.out.println("LCM="+max);
    }
}
