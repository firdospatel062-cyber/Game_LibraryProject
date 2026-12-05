

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class OnlineGameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class OnlineGameTest
{
    /**
     * Default constructor for test class OnlineGameTest
     */
    public OnlineGameTest()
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
    // getRegion returns the server region

        @Test
    public void testGetRegion() {
        OnlineGame o = new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East");
        assertEquals("NA-East", o.getRegion());
    }
    // setRegion changes the server region
    @Test
    public void testSetRegion() {
        OnlineGame o = new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East");
        o.setRegion("Europe");
        assertEquals("Europe", o.getRegion());
    }
    // Online games with the same details are equal

    @Test
    public void testEquals() {
        OnlineGame a = new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East");
        OnlineGame b = new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East");
        assertTrue(a.equals(b));
    }
    // Games with different regions are not equal
    
    @Test
    public void testNotEqualsWithDifferentRegion() {
        OnlineGame a = new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East");
        OnlineGame b = new OnlineGame("Fortnite", "ACTION", "PC", "T", "Europe");
        assertFalse(a.equals(b));
    }
}