import java.util.Scanner;
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}
public class studentmark{
    static void checkmarks(int marks) throws InvalidMarksException{
        if( marks<0 || marks>100 ){
            throw new InvalidMarksException("Invalid marks");
        }
        if ( marks > 40 ){
            System.out.println("Passed");
        }
        else{
            System.out.println("Failed");
        }
    }
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter Student marks:");
        int marks = sc.nextInt();

        try{
            checkmarks(marks);
        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
} 
    

