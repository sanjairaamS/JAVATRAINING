import java.util.Scanner;
public class sumofdigit {
    static int sum(int n){
        if(n==0){
            return 0;
        }
        return(n%10)+sum(n/10);
    }
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in) ;
     System.err.println("enter a number: ");
     int n = sc.nextInt();
     int result = sum(n);
     System.err.println(result);
     sc.close();  
    }
    
}
