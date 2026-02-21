package Testngattributes;


import org.testng.annotations.Test;

public class logintest {
	@Test (priority=1,groups = {"sanity"})
	void loginbyemail()  {
		System.out.println("opening website");
	}
	
   
	@Test (priority=2,groups = {"sanity"})
	void loginbyfb()  {
		System.out.println("opening by fb ");
	}
	
   
	@Test (priority=3,groups = {"sanity"})
	void loginbytwitter()  {
	
		System.out.println("opening  by twitter ");
	
}}
