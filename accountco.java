public class accountco {
    String name;
    int  acc_no;
    double balance;

    void accdetails(){
        System.out.println("student name: "+ name);
        System.out.println("Account No:  "+acc_no );
        System.out.println("Balance: "+ balance);
    }
    public static void main(String[] args) {
        accountco s = new accountco();
        s.name="raam";
        s.acc_no = 1234566778;
        s.balance=85000.75;
        s.accdetails();

    }

}


