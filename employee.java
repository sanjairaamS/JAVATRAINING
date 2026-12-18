public class employee {
    String name;
    double salary;
    int experience;

    void employeestatus(){
        System.out.println("Name: "+ name);
        System.out.println("Salary: "+ salary);
        System.out.println("Experience: "+ experience+"years" );
    }

    public static void main(String[] args) {
        employee s = new employee();
        s.name = "raam";
        s.salary = 90000;
        s.experience = 5;
        s.employeestatus();
    }
}
