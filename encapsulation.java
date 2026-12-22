class encapsulation {
      //private variable - data hiding
      private double balance;
      //method to deposite money
    public void deposit(double amount){
        if(amount>0){
            balance = balance + amount;
            System.out.println("Amount deposited:"+ amount);
        }
        else{
            System.out.println("Invalid deposite amount");
        }
    }
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdrawn:"+amount);
        }else{
            System.out.println("Insufficient amount");
        }
    }
    //method to display amount
    public void displayBalance(){
        System.out.println("Current balance:"+ balance);
    }

public static void main(String[] args) {
        encapsulation b = new encapsulation();

        b.deposit(5000);
        b.withdraw(2000);
        b.displayBalance();

}}