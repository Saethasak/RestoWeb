

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class RecipeAnalyze.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeAnalyze
{
    /**
     * Default constructor for test class RecipeAnalyze
     */
    public RecipeAnalyze()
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
        Recipe recipe1 = new Recipe("Buldak", "HAi", 2);
        recipe1.setTitle("EpicFood");
    }
}
