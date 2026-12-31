import java.util.function.Consumer;
public class lamda1 {
    public static void main(String[] args) {
        Consumer<String>display = name ->{
            System.out.println("Student Name: " +name);
        };
        display.accept("Raam");
    } 
    
}
