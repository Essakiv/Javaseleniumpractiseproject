package Testngpractise;

import org.testng.annotations.Test;

public class firsttestcasetestng {

        @Test (priority=1)
		void openwebsite (){
			System.out.println("opening website");
		} @Test (priority=2)
		void loginpage (){
			System.out.println("opening loginpage");
		} @Test (priority=3)
		void logout(){
			System.out.println("logging out from  website");
		}
	}

