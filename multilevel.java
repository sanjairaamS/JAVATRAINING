 class multi {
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
class manager extends multi{
    void man() {
        System.out.println("im Manager");
    
    }

}
class developer extends manager{
    void dev(){
        System.out.println("iam Developer");
        
    }

}
public class multilevel{
public static void main(String[] args) {
                                                                                                                                                                                                                                                                
    developer d = new developer();
    
    
    d.dev(); 
    d.display();

}}


