import java.util.Scanner;
 public class primeno { 
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n = Sc.nextInt();

        boolean isprime=true;
        if(n<=1){
            isprime= false;
        }else{ 
            for (int i = 2; i < n; i++){
                if(n%i==0){
                    isprime = false;
                    break;

            }}
        }

        if(isprime){
            System.out.println(n +" is a prime number");
        }else{
            System.out.println(n+" is not a prime number");
        }
        Sc.close();
    }
    
}
