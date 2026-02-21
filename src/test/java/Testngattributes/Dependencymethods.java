package Testngattributes;


import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependencymethods {

	@Test (priority=1)
	void openapp()  {
		Assert.assertTrue(true);
	}
	
   
	@Test (priority=2, dependsOnMethods= {"openapp"})
	void loginapp()  {
		Assert.assertTrue(true);
	}
	
   
	@Test(priority=3, dependsOnMethods= {"openapp","loginapp"})
	void search()  {
	
       Assert.assertTrue(true);}
	@Test (priority=4, dependsOnMethods= {"search"})
	void advsearch()  {
		
	       Assert.assertTrue(true);}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
