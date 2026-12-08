

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AutomationPremiumUser.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AutomationPremiumUser
{
    /**
     * Default constructor for test class AutomationPremiumUser
     */
    public AutomationPremiumUser()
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
    public void premiumtest()
    {
        PremiumUser premiumU1 = new PremiumUser("Nelson", 2, "mhm bad", "[VIP THE GOAT]");
        assertEquals("Nelson", premiumU1.getPremiumBanner());
        assertEquals("Nelson", premiumU1.getUserAttribute());
        assertEquals("Nelson", premiumU1.toString());
    }
}
