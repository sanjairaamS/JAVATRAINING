
import java.util.*;
class student {
    int id;
    String name;
    int marks;

    student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}
class NameComparator implements Comparator<student> {
    public int compare(student s1, student s2) {
        return s1.name.compareTo(s2.name);
    }
}
public class comp1 {
    public static void main(String[] args) {
        ArrayList<student> students = new ArrayList<>();

        students.add(new student(101, "", 85));
        students.add(new student(102, "Drake", 90));
        students.add(new student(103, "Bob Marley", 75));
        students.add(new student(104, "Wiz Khalifa", 80));

        Collections.sort(students, new NameComparator());
        for (student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}

    

