

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class TestingRecipeBookWeb.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TestingRecipeBookWeb
{
    /**
     * Default constructor for test class TestingRecipeBookWeb
     */
    public TestingRecipeBookWeb()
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
    public void RecipeBookWeb()
    {
        RecipeBookWeb recipeBo1 = new RecipeBookWeb();
        recipeBo1.createRecipe();
    }
}
