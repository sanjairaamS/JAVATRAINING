import java.util.*;
public class collect3 {
    public static void main(String[] args) {
        ArrayList<String>products = new ArrayList<>();

        products.add("milk");
        products.add("curd");
        products.add("panner");
        products.add("ghee");
        products.add("butter milk");
        products.add("cheese");

        System.out.println("Products:    "+products);
        products.set(1,"Goat");

        System.out.println(products.contains("ghee"));

        System.out.println(products);
        products.remove(4);
        System.out.println(products);

        System.out.println("FINAL PRODUCTS: " +products);
        

        
    }
    
}
