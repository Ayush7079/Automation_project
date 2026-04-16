package learning_TestNG;

import org.testng.annotations.Test;

public class Priority_Attribute {
	@Test(priority = 1)
	public void signupTest() {
		org.testng.Reporter.log("sign up successfuly...",true);
	}
	
	@Test(priority = 2)
	public void loginTest() {
		org.testng.Reporter.log("logged in successfully..",true);
	}
	@Test(priority = 3)
	public void productAdd() {
		org.testng.Reporter.log("product add...",true);
	}
}
