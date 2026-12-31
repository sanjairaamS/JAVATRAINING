public class genericmethod1{
    public static <T> void display(T value){
        System.out.println("Value: "+value);
    }
    public static void main(String[] args) {
        display(100);
        display("java program");
        display(80.8);
        display('A');
    }
}
  