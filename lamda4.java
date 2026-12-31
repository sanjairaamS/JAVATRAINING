import java.util.ArrayList;
public class lamda4 {
    public static void main(String[] args){
        ArrayList<String>names = new ArrayList<>();
        names.add("Prathee");
        names.add("Praneeth");
        names.add("Karthii");
        names.add("Dhakshaa");

        names.forEach( name-> System.out.println(name));

    }
    
}
