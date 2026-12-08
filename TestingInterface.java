

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class Testing.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TestingInterface
{
    
    /**
     * Default constructor for test class Testing
     */
    public TestingInterface()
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
    public void Tester()
    {
        System.out.println("Test");
    }

    @Test
    public void InterfaceTesting()
    {
        Interface interfac1 = new Interface();
        interfac1.run();
    }
}

