public class GameSession {
    private Game game;
    private int minutes;

    public GameSession(Game game, int minutes) {
        this.game = game;
        this.minutes = minutes;
    }

    public void printSession() {
        System.out.println(game.getTitle() + " - " + minutes + " min");
    }
}