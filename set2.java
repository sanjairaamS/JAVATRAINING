import java.util.*;
public class set2 {
    public static void main(String[]args){
        LinkedHashSet<String> course = new LinkedHashSet<>();

        course.add("EEE");
        course.add("ECE");
        course.add("IT");
        course.add("BME");

        System.out.println(course.contains     ("IT"));
        System.out.println(course.remove   ("ECE"));
        System.out.println(course);
        System.out.println(course.size());
          
    }
    
}

    

