package Movies;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Interstellar", 9.5, 2014));
        movies.add(new Movie("Avatar", 8.1, 2009));
        movies.add(new Movie("Dune", 8.1, 2021));

        Comparator<Movie> byRating =
                (a, b) -> Double.compare(b.rating, a.rating);

        Comparator<Movie> byYear =
                (a, b) -> b.year - a.year;

        Comparator<Movie> byTitle =
                (a, b) -> a.title.compareTo(b.title);

        // Комбинирование
        movies.sort(byRating.thenComparing(byYear));

        System.out.println(movies);
    }
}