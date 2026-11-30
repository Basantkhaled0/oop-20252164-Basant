
import java.util.Scanner;

class Movie {

    // a) Instance variables
    private String movieTitle;
    private String director;
    private double rating;

    // b) Parameterized constructor
    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    // b) Unparameterized constructor
    public Movie() {
        movieTitle = "Unknown";
        director = "Unknown";
        rating = 0.0;
    }

    // c) Update rating
    public void updateRating(double newRating) {
        rating = newRating;
    }

    // d) Check if recommended
    public boolean isRecommended() {
        return rating >= 7.5;
    }

    // e) Getters
    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}


// Test program
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // f) Read number of movies
        System.out.print("Enter number of movies: ");
        int n = input.nextInt();

        // Create array of Movie objects
        Movie[] movies = new Movie[n];

        // Read movies information
        for (int i = 0; i < n; i++) {

            System.out.println("Enter information for movie " + (i + 1));

            System.out.print("Enter movie title: ");
            String title = input.next();

            System.out.print("Enter director: ");
            String director = input.next();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();

            movies[i] = new Movie(title, director, rating);
        }

        // Update rating of one movie
        System.out.print("Enter movie number to update rating: ");
        int index = input.nextInt();

        System.out.print("Enter new rating: ");
        double newRating = input.nextDouble();

        movies[index - 1].updateRating(newRating);

        // Display all movies
        for (int i = 0; i < n; i++) {

            System.out.println("\nMovie " + (i + 1));

            System.out.println("Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());

            System.out.println("Recommended: " + movies[i].isRecommended());
        }

    }
}
