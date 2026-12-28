class payment{
    double amount;
    payment(double amount){
        this.amount = amount;
    }
    void processpayment(){
        System.out.println("payment");
    }
}
class UPIPayment extends payment{
    UPIPayment(double amount){
        super(amount);
    }
    @Override
    void processpayment(){
        System.out.println("UPIPayment:" + amount);
    }
}
class CreditCardPayment extends payment{
    CreditCardPayment(double amount){
        super(amount);
    }
    @Override
    void processpayment(){
        System.out.println("Creditcardpayment:" + amount);
    }
}
class CashPayment extends payment{
    CashPayment(double amount){
        super(amount);
    }
    @Override
    void processpayment(){
        System.out.println("CashPayment:" + amount);
    }
}
public class payment_banking{
    public static void main(String[] args){
        UPIPayment u = new UPIPayment(1500);
        CreditCardPayment c = new CreditCardPayment(2000);
        CashPayment c1 = new CashPayment(2500);
        u.processpayment();
        c.processpayment();
        c1.processpayment();
    }
}

    

