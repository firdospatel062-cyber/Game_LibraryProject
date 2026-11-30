public class MultiPlayerGame extends Game {
    private int maxPlayers;

    public MultiPlayerGame(String title, String genre, String platform,
                           String ageRating, int maxPlayers) {
        super(title, genre, platform, ageRating);
        this.maxPlayers = maxPlayers;
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("   Type: Multi-player, max players: " + maxPlayers);
    }
}