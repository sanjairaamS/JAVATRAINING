public class genericmethod2 {
    
    public static <T,U> void display(T name,U mark){
        System.out.println("Name: "+ name);
        System.out.println("Mark: "+ mark);
        System.out.println("-------------- ");

    }
    public static void main(String[] args) {
        display("srii",90);
        display("Raam",85);
        display("Prathee",89);
        display("Dhaksha",86);
    }
}


