import java.util.function.BiFunction;
public class lamda_prob2{
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> 
        add = (a ,b) -> a+b;
        int result = add.apply(100,77);
        System.out.println("Sum: "+result);
    }}

    