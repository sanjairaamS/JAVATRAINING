import java.util.Scanner;
public class dowhile2 {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("hello java");
            System.out.println("hello python");
            System.out.println("hello c++");
            System.out.println("c");
            choice= Sc.nextInt();
        }
        while(choice!=0);
           System.out.println("exit");
           Sc.close();
    }
    
}
