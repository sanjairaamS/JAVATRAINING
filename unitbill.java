import java.util.Scanner;
public class unitbill{
    public static void main(String[]args){
        Scanner Sc= new Scanner(System.in);
        System.out.println("enter your unit:");
        int unit=Sc.nextInt();
        double bill;

            if(unit<0){
                System.out.println("invalid bill");
            }
            else if(unit<=100){
                bill=unit*1.5;
                System.out.println("your bill is:"+bill);
            }
            else if(unit<=200){
                bill=unit*2.5;
                System.out.println("your bill is:"+bill);
            }
            else if (unit<300){
                bill=unit*3.5;
                System.out.println("your bill is:"+bill);
            }
            else{
                bill=unit*4.5;
                System.out.println("your bill is:"+bill);
            }
        }
    }
