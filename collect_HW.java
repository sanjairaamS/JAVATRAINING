import java.util.*;
public class collect_HW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Watchlist: " + movies);

        System.out.print("Enter new movie: ");
        String movie = sc.nextLine();

        System.out.print("Enter index: ");
        int index = sc.nextInt();
        sc.nextLine();

        try {
            movies.add(index, movie);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }

        System.out.print("Enter movie to remove: ");
        movies.remove(sc.nextLine());

        System.out.print("Enter movie to search: ");
        System.out.println(movies.contains(sc.nextLine()));

        System.out.print("Enter index to display movie: ");
        int i = sc.nextInt();

        try {
            System.out.println(movies.get(i));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }

        Collections.sort(movies);

        System.out.println("Final watchlist: " + movies);
        System.out.println("Total movies: " + movies.size());
        sc.close();
    }
}

