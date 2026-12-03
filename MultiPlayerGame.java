public class MultiPlayerGame extends Game {
    private int maxPlayers;

    public MultiPlayerGame(String title, String genre, String platform, String ageRating, int maxPlayers) {
        super(title, genre, platform, ageRating);
        this.maxPlayers = maxPlayers;
    }

    public int getMaxPlayerss() { return maxPlayers; }
    
    public void setMaxPlayers(int maxPlayers) { this.maxPlayers = maxPlayers; }
    
    public String toString(){
        //Returns the game details as text
        return super.toString() + " | Multi-Player, max players: " + maxPlayers;
    }
    
    public boolean equals(Object other){
        //Equals if the game parts and the max players are equals.
        if (other instanceof MultiPlayerGame){
            MultiPlayerGame m = (MultiPlayerGame) other;
            return super.equals(other) && maxPlayers == m.maxPlayers;
        }
        return false;
    }
}