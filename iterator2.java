import java.util.*;
public class iterator2 {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("Tamil");
        subjects.add("Math");
        subjects.add("English");
        subjects.add("Physics");

        ListIterator<String> itr = subjects.listIterator();
        System.out.println("Forward Direction");
        while(itr.hasNext()){

            System.out.println(itr.next() );
            String name = itr.previous();
            if(name.equals("praneeth")){
                itr.remove();
            }
        }
        System.out.println("Updated student list");
        System.out.println(subjects);
    }
    
}

