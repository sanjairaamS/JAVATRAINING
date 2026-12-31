import java.util.LinkedList;

public class collect6 {
    public static void main(String[] args) {
        LinkedList<String> movies = new LinkedList<>();
        // Add 5 movies
        movies.add("Veeram");
        movies.add("GBU");
        movies.add("billa");
        movies.add("Jailer");
        movies.add("Kaithi");
        System.out.println("Movie list: " + movies);
        movies.addFirst("Ghilli");
        movies.addLast("mankatha");
        System.out.println("Updated list: " + movies);
        System.out.println("First movie: " + movies.peek());
        System.out.println("Removed movie: " + movies.poll());
        if (movies.contains("billa")) {
            movies.remove("billa");
            System.out.println("billa is removed");
        }
        else {
            System.out.println("Movie not found");
        }
        System.out.println("Final movie list: " + movies);
    }
}

    

