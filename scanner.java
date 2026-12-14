import java.util.Scanner;
public class scanner {
    public static void main(String[]args){
        Scanner Sc= new Scanner (System.in);
        System.out.print("enter your name:");
        String name= Sc.nextLine();

        System.out.print("enter your age:");
        int age= Sc.nextInt();

        System.out.print("enter your mark:");
        double mark= Sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);

        Sc.close();



    }
    
}
