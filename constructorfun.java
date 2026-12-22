class Student {
    String name = "ABC";
    void display(){
        System.out.println(name);
    }
    void show(Student s){
        s.display();
    }
    void callDisplay(){
        //passing current object
        show(this);
    }
    
}
public class constructorfun{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.callDisplay();
    }
}
