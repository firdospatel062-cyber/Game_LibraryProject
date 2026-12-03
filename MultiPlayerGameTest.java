

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class MultiPlayerGameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MultiPlayerGameTest
{
    /**
     * Default constructor for test class MultiPlayerGameTest
     */
    public MultiPlayerGameTest()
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
    public void testGetMaxPlayers(){
        MultiPlayerGame m = new MultiPlayerGame("Mario Kart", "SPORTS", "SWITCH", "E", 4);
        assertEquals(4, m.getMaxPlayers());
    }
    
    @Test
    public void testSetMaxPlayers(){
        MultiPlayerGame m = new MultiPlayerGame("Mario Kart", "SPORTS","SWITCH","E", 4);
        m.setMaxPlayers(2);
        assertEquals(2, m.getMaxPlayers());
    }
    
    @Test
    public void testEquals(){
        MultiPlayerGame a = new MultiPlayerGame("Mario Kart", "SPORTS", "SWITCH", "E", 4);
        MultiPlayerGame b = new MultiPlayerGame("Mario Kart", "SPORTS", "SWITCH", "E", 4);
        assertTrue(a.equals(b));
    }
}