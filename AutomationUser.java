

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AutomationUser.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AutomationUser
{
    /**
     * Default constructor for test class AutomationUser
     */
    public AutomationUser()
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
    public void User()
    {
        User user1 = new User("Jeremy", 3, "yey");
        assertEquals("Jeremy", user1.getCommentary());
        assertEquals("Jeremy", user1.getRating());
        assertEquals("Jeremy", user1.getUserAttribute());
        assertEquals("Jeremy", user1.getUserName());
        assertEquals("Jeremy", user1.toString());
    }
}
