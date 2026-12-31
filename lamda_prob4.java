import java.util.function.Predicate;

public class lamda_prob4{
    public static void main(String[] args) {

        Predicate<Integer> check = (n) -> n % 2 == 0;

        int num = 10;

        if (check.test(num)) {
            System.out.println(num + " is Even");
        }
        else {
            System.out.println(num + " is Odd");
        }
    }
}