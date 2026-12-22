 class Student {
    String name;
    int age;
    String dept;

    Student(){
        name = "unknown";
        age = 0;
        dept = "not assign";
    }

    Student(String n){
        name = "raam";
        age = 0;
        dept = "EEE";
    }

    Student(String n,int a){
        name = n;
        age = a;
        dept = "IT";

    }
    Student(String n,int a , String d){
        name = n;
        age = a;
        dept = d;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
    }
}
public class construct{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("raam");
        Student s3 = new Student("Govindha",18);
        Student s4 = new Student("Dhaksha",18,"EEE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
    
}
