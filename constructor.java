
    class Student{
    String name;
    int age;

    Student(String n,int a){
        name = n;
        age = a;
    }

    void display(){
        System.out.println("Student name: "+ name);
        System.out.println("age: "+ age);
    }
}
public class constructor {
public static void main(String[]args){
    Student s1 = new Student("raam",18);
    Student s2 = new Student("abcd",18);

    s1.display();
    s2.display();
}
}