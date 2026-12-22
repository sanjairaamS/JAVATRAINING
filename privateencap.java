
    class Student {
    private int m = 90;

    public void displayMarks() {
        System.out.println("Student mark: " + m);
    }
}

public class privateencap {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.displayMarks();
    }
} 

