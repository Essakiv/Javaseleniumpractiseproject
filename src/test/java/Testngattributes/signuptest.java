package Testngattributes;

import org.testng.annotations.Test;

public class signuptest {
	@Test (priority=1,groups = {"regression"})
	void signbyemail()  {
		System.out.println("signing website");
	}
	
   
	@Test (priority=2,groups = {"regression"})
	void siginbyfb()  {
		System.out.println("signing by fb ");
	}
	
   
	@Test (priority=3,groups = {"regression"})
	void signbytwitter()  {
	
		System.out.println("signing  by twitter ");
	
	}}
