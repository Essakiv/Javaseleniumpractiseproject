package Testnglisteners;

import org.testng.Assert;
import org.testng.annotations.Test;
public class Listenerspractisetestcase {



public class LoginTest {

    @Test
    public void testPass() {
        Assert.assertTrue(true);
    }

    @Test
    public void testFail() {
        Assert.assertTrue(false);
    }

    @Test
    public void testSkip() {
        throw new RuntimeException("Skipping test");
    } 
    }
}

