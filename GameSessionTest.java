

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameSessionTest.
 *
 * @author  (Fatima Mousawi)
 * @version (Fall 2026)
 */
public class GameSessionTest
{
    /**
     * Default constructor for test class GameSessionTest
     */
    public GameSessionTest()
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
    
    @Test
    public void testGetMinutes(){
        Game g = new Game("Zelda", "RPG", "SWITCH", "E");
        GameSession s = new GameSession(g, 30);
        assertEquals(30, s.getMinutes());
    }
    
    @Test
    public void testSetMinutes(){
        Game g = new Game("Zelda", "RPG", "SWITCH", "E");
        GameSession s = new GameSession(g, 30);
        s.setMinutes(45);
        assertEquals(45, s.getMinutes());
    }
    
    @Test
    public void testToString(){
        Game g = new Game("Zelda", "RPG", "SWITCH", "E");
        GameSession s = new GameSession(g, 30);
        assertEquals("Zelda - 30 min", s.toString());
    }
    
    @Test
    public void testEquals(){
        Game g = new Game("Zelda", "RPG", "SWITCH", "E");
        GameSession a = new GameSession(g, 30);
        GameSession b = new GameSession(g, 30);
        assertTrue(a.equals(b));
    }
}