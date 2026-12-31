 import java.util.Scanner;

class InsufficientBalance extends Exception
{
    InsufficientBalance(String Message)
    {
        super(Message);
    }
}

public class except7 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
  
        double balance = sc.nextDouble();
        double withdrawal = sc.nextDouble();

        try
        {
            if(withdrawal <= 0 || withdrawal > balance)
            {
                throw new InsufficientBalance("Invalid withdrawal Amount");
            }

            balance = balance - withdrawal;

            System.out.println("Remaining Balance: " + balance);
        }
        catch(InsufficientBalance e)
        {
            System.out.println(e.getMessage());
        }
    }
}
