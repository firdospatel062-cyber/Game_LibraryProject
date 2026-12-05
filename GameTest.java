

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameTest.
 *
 * @author  firdos Patel 
 * @version1
 */
public class GameTest
{
    /**
     * Default constructor for test class GameTest
     */
    public GameTest()
    {
        
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    } 
    // A game with no ratings has an average of 0

    @Test
public void testAverageWithNoRatings() {
    Game g = new Game("Zelda", "RPG", "SWITCH", "E");
    assertEquals(0.0, g.getAverageRating(), 0.01);
}
// Ratings 4 and 5 give an average of 4.5
@Test
public void testAverageWithRatings() {
    Game g = new Game("Zelda", "RPG", "SWITCH", "E");
    g.addRating(4);
    g.addRating(5);
    assertEquals(4.5, g.getAverageRating(), 0.01);
}
// setTitle changes the title

@Test
public void testSetTitle() {
    Game g = new Game("Zelda", "RPG", "SWITCH", "E");
    g.setTitle("Mario");
    assertEquals("Mario", g.getTitle());
}
// Two games with the same title and platform are equal
@Test
public void testEqualsSameGame() {
    Game a = new Game("Zelda", "RPG", "SWITCH", "E");
    Game b = new Game("Zelda", "RPG", "SWITCH", "E");
    assertTrue(a.equals(b));
}
// Games with different titles are not equal
@Test
public void testEqualsDifferentGame() {
    Game a = new Game("Zelda", "RPG", "SWITCH", "E");
    Game b = new Game("Mario", "RPG", "SWITCH", "E");
    assertFalse(a.equals(b));
}
// toString returns the game's details as text
@Test
public void testToString() {
    Game g = new Game("Zelda", "RPG", "SWITCH", "E");
    assertEquals("Zelda | RPG | SWITCH | E | Avg rating: 0.0", g.toString());
}
}