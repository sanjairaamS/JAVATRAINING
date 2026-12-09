import java.util.Scanner;
public class nestedif {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("enetr your mark:");
        int mark = Sc.nextInt();

        if(mark>=35){
            System.out.println("pass");

            if(mark>85)
                System.out.println("distinction");
        }
        else{
            System.out.println("nat distinction");
        }
    
        Sc.close();
    }
    
}
