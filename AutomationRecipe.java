

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AutomationRecipe.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AutomationRecipe
{
    /**
     * Default constructor for test class AutomationRecipe
     */
    public AutomationRecipe()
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
    public void Recipe()
    {
        Recipe recipe1 = new Recipe("Ramen", "cool", 5);
        assertEquals("Ramen", recipe1.addTag("cool"));
    }
}
