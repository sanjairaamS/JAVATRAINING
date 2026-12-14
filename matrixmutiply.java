import java.util.Scanner;
public class matrixmutiply {
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter number of rows of the 1st matrix:");
       int r1= sc.nextInt();
       System.out.print("Enetr number of columns of the 1st matrix:");
       int c1 = sc.nextInt();

       System.out.print("Enter number of rows of the 2nd matrix:");
       int r2= sc.nextInt();
       System.out.print("Enetr number of columns of the 2nd matrix:");
       int c2 = sc.nextInt();

       if(c1!=r2){
        System.out.println("Matrix Multiplication is not possible");
        return;
        }

        int[][]A=new int[r1][c1];
        int[][]B=new int[r2][c2];
        int[][]product=new int[r1][c2];

        System.out.print("Enter the element of the matrix A: ");
        for(int i =0;i <r1; i++){
            for(int j=0;j <c1;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.print("Enter the element of the matrix B:");
        for(int i =0;i <r2;i++){
            for(int j =0; j<c2;j++){
                B[i][j]=sc.nextInt();
            }
        }
        for(int i =0;i<r1;i++){
            for(int j = 0;j<c2;j++){
                product[i][j]=0;
                for(int k=0; k<c1; k++){
                    product[i][j]+= A[i][k]*B[k][j];
                }
            }
        }

        System.out.println("The product of the matrices is:");
        for(int i=0; i<r1; i++){
            for(int j=0; j<c2; j++){
                System.out.print(product[i][j]+" ");
            }
            System.out.println();
        }

    }
    
}
