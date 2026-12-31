import java.util.Scanner;
public class exc_prob2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter Password :");
        String pass = sc.nextLine();

        if(pass.length()<8){
            throw new IllegalArgumentException(" it should contains 8 char");
        }
        else{
            System.out.println("password updated");
        }}
        catch(IllegalArgumentException e ){
            System.out.println(e.getMessage());
        }
    }
    
}
