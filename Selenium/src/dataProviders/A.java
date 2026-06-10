package dataProviders;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class A {

	

	    @Test(priority=2)
	    public void loginTest() {
	        Reporter.log("jsbhs");
	    }

	    @Test(priority=1)
	    public void addToCartTest() {
	        Reporter.log("hsjbh");
	    }

	    @Test(priority=3)
	    public void checkoutTest() {
	        Reporter.log("hjjbjhvj");
	    }
	}
	
	


