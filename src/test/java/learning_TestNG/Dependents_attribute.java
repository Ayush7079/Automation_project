package learning_TestNG;

import org.testng.annotations.Test;

public class Dependents_attribute {
	@Test
	public void signupTest() {
		org.testng.Reporter.log("sign up successfuly...",true);
	}
	
	@Test(dependsOnMethods = "signupTest") 		// for single agrument on depentsOnmethod
	public void loginTest() {
		org.testng.Reporter.log("logged in successfully..",true);
	}
	@Test(dependsOnMethods = {"signupTest","loginTest"}) 	// for passing multipale agu in dependentsOnMethod
	public void productAdd() {
		org.testng.Reporter.log("product add...",true);
	}
}
