
/**
 * Write a description of class SinglePlayerGame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SinglePlayerGame extends Game {
  public SinglePlayerGame(String title, String genre, String platform, String ageRating)
  {
      //Creates a single player game.
      super (title, genre, platform, ageRating);
  }
  
  public String toString(){
      //Returns the game's details as text.
      return super.toString() + " | Single-Player";
  }
  
  public boolean equals(Object other){
      return other instanceof SinglePlayerGame && super.equals(other);
  }
}