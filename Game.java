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

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getPlatform() { return platform; }
    public String getAgeRating() { return ageRating; }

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
        if (ratings.size() == 0) {
            return 0;
        }
        int sum = 0;
        for (int r : ratings) {
            sum += r;
        }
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
        if (other instanceof Game) {
            Game g = (Game) other;
            return title.equals(g.title) && platform.equals(g.platform);
        }
        return false;
    }
}