
import java.util.Scanner;

public class employee2 {

    static int[] salary = new int[100];
    static int count = 0;

    static void name(String name) {
        System.out.println("Employee name: " + name);
    }

    static void salary(int s) {
        salary[count] = s;
        count++;
        System.out.println("Salary: " + s);
    }

    static void highestsalary() {
        if (count == 0) {
            System.out.println("No salary entered");
            return;
        }

        int max = salary[0];

        for (int i = 1; i < count; i++) {
            if (max < salary[i]) {
                max = salary[i];
            }
        }

        System.out.println("Highest salary: " + max);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of employees:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter employee name:");
            String empName = sc.next();

            name(empName);

            System.out.println("Enter salary:");
            int s = sc.nextInt();

            salary(s);
        }

        highestsalary();

        sc.close();
    }
}
