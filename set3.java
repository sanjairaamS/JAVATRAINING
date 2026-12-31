
import java.util.TreeSet;

public class set3 {
    public static void main(String[] args) {
        TreeSet<Integer>price = new TreeSet<>();
        
        price.add(1000);
        price.add(1100);
        price.add(800);
        price.add(2000);
        price.add(1500);

        System.out.println("Ascending order: "+price);
        System.out.println("Descending order: "+price.descendingSet());
        System.out.println("Smallest: "+price.first   ());
        System.out.println("Largest: "+price.last());
    }
}
