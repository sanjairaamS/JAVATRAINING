import java.util.Scanner;
 public class matrixsubraction {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int rows= sc.nextInt();
        System.out.print("Enter number of columns:");
        int columns= sc.nextInt();

        int[][]A= new int[rows][columns];
        int[][]B= new int[rows][columns];
        int[][]C= new int[rows][columns];

        System.out.println("Enter first matrix:");
            for(int i =0;i<rows;i++){
                for(int j=0;j<columns;j++){
                    A[i][j] = sc.nextInt();
                }
            }

        System.out.println("Enter second matrix:");
            for(int i=0 ;i<rows;i++){
                for(int j=0;j<columns;j++){
                    B[i][j] = sc.nextInt();
                }
            }

        System.out.println("subraction");
            for(int i=0;i<rows;i++){
                for(int j=0;j<columns;j++){
                    C[i][j]=A[i][j]-B[i][j];
                }
            }

            for(int i=0;i<rows;i++){
                for(int j=0;j<columns;j++){
                    System.out.print(C[i][j]+" ");
        
    }

        System.out.println();
}}}
