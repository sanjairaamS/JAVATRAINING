
    class Student{
    String name ;
    int age;
    String department;
        //constructor 1 : no parameters
    Student(){
        name = "unknown";
        age = 0;
        department = "Not assign";
    }
        //constructor 2 : one parameter
    Student(String n){
        name = "n";
        age = 67;
        department = "EEE";
    }
        //constructor 3 : two parameters
    Student(String n , int a){
        name = n;
        age = a; 
        department = "ECE";
    }
        //constructor 4 : three parameters
    Student(String n , int a , String d){
        name = n;
        age = a;
        department = d;
    }
    void display() {
        System.out.println("Student Name : " + name);
        System.out.println("Age           : " + age);
        System.out.println("Department    : " + department);
        System.out.println("--------------------------");
}
    }
public class constructrr {
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student("praneeth");
        Student s3 = new Student("sri",67);
        Student s4 = new Student("GD",911,"EEE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
    

