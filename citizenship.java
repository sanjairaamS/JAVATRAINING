import java.util.Scanner;
public class citizenship {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age= Sc.nextInt();
        System.out.println("enter you citizenship in caps:");
        String citizen = Sc.next();

    if(age>=18){
               if( citizen. equals("INDIAN")){
                  System.out.println("ELIGIBLE TO VOTE");}
               else{
                   System.out.println("NOT ELIGIBLE TO VOTE");
               }}
    else{
        System.out.println("NOT ELIGIBLE TO VOTE");

    }
}
}