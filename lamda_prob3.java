import java.util.function.BiFunction;
public class lamda_prob3{
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> 
        multiply = (a ,b) -> a*b;
        int result = multiply.apply(5,3);
        System.out.println("Multiplication: "+result);
    }}

    
    

