 class Company {
    String company = "infosys";
    void display(){
        System.out.println(company);
        
    }
}
class manager extends Company{
    void man() {
        System.out.println("im Manager");
    
    }

}
class developer extends Company{
    void dev(){
        System.out.println("iam Developer");
        
    }

}
public class hierarc{
public static void main(String[] args) {
    manager m = new manager();   
                                                                                                                                                                                                                                                          
    developer d = new developer();
    m.display();   
    m.man();  
    d.display();
    d.dev();
}}
    

