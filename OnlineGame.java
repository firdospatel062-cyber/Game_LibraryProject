public class OnlineGame extends Game {
    private String region;

    public OnlineGame(String title, String genre, String platform, String ageRating, String region) {
        super(title, genre, platform, ageRating);
        this.region = region;
    }

    public String getRegion(){ return region; }
    
    public void setRegion(String region){ this.region = region; }
    
    public String toString(){
        //Returns the game details as text
        return super.toString() + " | Online, server: " + region;
    }
    
    public boolean equals(Object other){
        //Equals if the game parts and the region are equals.
        if (other instanceof OnlineGame){
            OnlineGame o = (OnlineGame) other;
            return super.equals(other) && region.equals(o.region);
        }
        return false;
    }
}