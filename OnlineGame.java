public class OnlineGame extends Game {
    private String region;

    public OnlineGame(String title, String genre, String platform,
                      String ageRating, String region) {
        super(title, genre, platform, ageRating);
        this.region = region;
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("   Type: Online, server: " + region);
    }
}