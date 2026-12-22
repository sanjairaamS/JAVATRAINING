public class emp {
    private int Salary = 50000;
    int age = 18;
    protected String dept = "EEE";
    public String name = "Raam";

    public void displayDetails(){
        System.out.println("Salary: "+Salary);
    }
    public class employee{
    }
    public static void main(String[] args){
        emp e = new emp();
        e.displayDetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:"+ e.dept);
    }

}