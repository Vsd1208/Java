import java.util.*;
class Movie {
    String title;
    int[] ratings;

    Movie(String title, int[] ratings) {
        this.title = title;
        this.ratings = ratings;
    }

    double averageRating() {
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.length;
    }
}

public class Q4_MovieRatings {
    public static void main(String[] args) {
        Movie[] movies = {
            new Movie("Movie1", new int[]{4, 5, 5, 4, 5}),
            new Movie("Movie2", new int[]{3, 4, 4, 3, 4}),
            new Movie("Movie3", new int[]{5, 5, 4, 5, 5}),
            new Movie("Movie4", new int[]{4, 4, 4, 4, 4})
        };

        Movie best = movies[0];
        for (Movie m : movies) {
            if (m.averageRating() > best.averageRating()) best = m;
        }

        System.out.println("Best movie: " + best.title + " with avg rating " + best.averageRating());
    }
}