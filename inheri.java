 class emp_inherit {
    String company = "infosys";
    String name = "raam";
    int salary = 80000;
    void display(){
        System.out.println(company);
        System.out.println(name);
        System.out.println(salary);
        System.out.println("---------");
    }
}
class manager extends emp_inherit{
    void man() {
        System.out.println("im Manager");
    }

}
class developer extends emp_inherit{
    void dev(){
        System.out.println("iam Developer");
    }

}
public class inheri{
public static void main(String[] args) {
    manager m = new manager();
    developer d = new developer();
    m.man();
    m.display();
    d.dev(); 
    d.display();

}}
