package Testngattributes;

import org.testng.annotations.Test;

public class paymenttest {
	@Test (priority=1,groups = {"sanity,regression,functional"})
	void paymentbygpay()  {
		System.out.println("paymentbygpay");
	}
	
   
	@Test (priority=2,groups = {"sanity,regression,functional"})
	void paymentbyphonepe()  {
		System.out.println("paymentbyphonepay ");
	}
	
   
	@Test (priority=3,groups = {"sanity,regression,functional"})
	void paymentbypaytm()  {
	
		System.out.println("paymentbypaytm");
	
	}}


