import java.util.ArrayList;

/**
 * A game in the library: title, genre, platform, age rating and user ratings.
 *
 * @author Firdos Patel, Fatima Mousawi
 * @version Fall 2026
 */
public class Game {
    private String title;
    private String genre;
    private String platform;
    private String ageRating;
    private ArrayList<Integer> ratings;

    /**
     * Creates a game with no ratings yet.
     */
    public Game(String title, String genre, String platform, String ageRating) {
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.ageRating = ageRating;
        ratings = new ArrayList<Integer>();
    }
    // Getters: return the value of each field
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getPlatform() { return platform; }
    public String getAgeRating() { return ageRating; }
    // Setters: change the value of each field
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setPlatform(String platform) { this.platform = platform; }
    public void setAgeRating(String ageRating) { this.ageRating = ageRating; }

    /**
     * Adds a rating given by a user.
     */
    public void addRating(int rating) {
        ratings.add(rating);
    }

    /**
     * Returns the average of all ratings, or 0 if there are none.
     */
    public double getAverageRating() {
        // no ratings yet, so the average is 0
        if (ratings.size() == 0) {
            return 0;
        }
        int sum = 0;
        // add up every rating in the list
        for (int r : ratings) {
            sum += r;
        }
        // (double) keeps the decimals in the division
        return (double) sum / ratings.size();
    }

    /**
     * Prints the game's details on one line.
     */
    public void printDetails() {
        System.out.println(toString());
    }

    /**
     * Returns the game's details as text.
     */
    public String toString() {
        return title + " | " + genre + " | " + platform + " | "
            + ageRating + " | Avg rating: " + getAverageRating();
    }

    /**
     * Two games are equal if they have the same title and platform.
     */
    public boolean equals(Object other) {
        // check that the other object is a Game before comparing
        if (other instanceof Game) {
            // treat the other object as a Game so we can read its fields
            Game g = (Game) other;
            // same title and same platform means the same game
            return title.equals(g.title) && platform.equals(g.platform);
        }
        return false;
    }
}