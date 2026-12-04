public class GameSession {
    private Game game;
    private int minutes;

    public GameSession(Game game, int minutes) {
        this.game = game;
        this.minutes = minutes;
    }

    public Game getGame() { return game;}
    public int getMinutes(){ return minutes;}
    
    public void setGame(Game game){ this.game = game;}
    public void setMinutes(int minutes) { this.minutes = minutes;}
    
    public void printSession(){
        //Prints the session on one line.
        System.out.println(toString());
    }
    
    public String toString(){
        //Returns the session as a text
        return game.getTitle() + " - " + minutes +  " min";
    }
    
    public boolean equals(Object other){
        //Equals if the game and minutes are equals.
        if (other instanceof GameSession){
            GameSession s = (GameSession) other;
            return game.equals (s.game) && minutes == s.minutes;
        }
        return false;
    }
}