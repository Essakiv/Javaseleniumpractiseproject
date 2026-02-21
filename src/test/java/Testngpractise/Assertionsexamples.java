package Testngpractise;

import org.testng.Assert;  // Missing import added
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertionsexamples {
    
    @Test
    void test_hardAssertions() {
        System.out.println("Testing");
        System.out.println("Testing");
        
        Assert.assertEquals(1, 1);
        
        System.out.println("Testing");
        System.out.println("Testing");
    }
    
    @Test  
    void test_softAssertions() {
        System.out.println("Testing");
        System.out.println("Testing");
        
        SoftAssert sa = new SoftAssert();
        sa.assertEquals(1, 2);
        
        System.out.println("Testing");
        System.out.println("Testing");
        
        sa.assertAll();  
    }  
}  