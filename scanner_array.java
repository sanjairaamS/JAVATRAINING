import java.util.Scanner;
public class scanner_array {
    public static void main(String[]args){
        Scanner Sc=new Scanner(System.in);
        System.out.print("Enter size:");

        int n = Sc.nextInt();
        int[] arr= new int[n];

        System.out.println("enter "+ n +"numbers");
        for(int i=0;i<n;i++){
            arr[i]=Sc.nextInt();
        }
        System.out.println("Array elements are:");
        for (int i =0;i<n;i++){
            System.out.println(arr[i]);

            
        }
        Sc.close();
    }
}
