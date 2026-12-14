import java.util.Scanner;
public class matrixtranspose {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter thr number of rows of the matrix:");
        int rows= sc.nextInt();
        System.out.print("Enter thr number of columns of the matrix:");
        int columns= sc.nextInt();
        
        int[][] matrix = new int[rows][columns];
        int[][] transpose = new int[columns][rows];

        System.out.println("Enter the element of matrix:");
        for(int i=0; i<rows ;i++){
            for(int j=0; j<columns ;j++){
                matrix[i][j]= sc.nextInt();
            }
        }

        for(int i=0; i<rows ;i++){
            for(int j=0; j<columns; j++){
                transpose[j][i]=matrix[i][j];
            }
        }


        System.out.println("The Transpose of the matrix is :");
        for(int i=0; i<columns; i++){
            for(int j=0; j<rows; j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }

    
}}
