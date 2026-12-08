

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AutomationWeb.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AutomationWeb
{
    /**
     * Default constructor for test class AutomationWeb
     */
    public AutomationWeb()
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
    public void Web()
    {
        RecipeBookWeb recipeBo1 = new RecipeBookWeb();
        recipeBo1.createRecipe();
        recipeBo1.addUserCommentInRecipe();
        recipeBo1.printAllRecipeWAttribute();
    }
}
