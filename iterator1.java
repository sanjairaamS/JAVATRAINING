import java.util.*;
public class iterator1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("praneeth");
        students.add("dhaksha");
        students.add("Sri");
        students.add("prathee");

        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("praneeth")){
                itr.remove();
            }
        }
        System.out.println("Updated student list");
        System.out.println(students);
    }
    
}
