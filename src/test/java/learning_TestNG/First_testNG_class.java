package learning_TestNG;

import org.slf4j.helpers.Reporter;
import org.testng.annotations.Test;

public class First_testNG_class {

	@Test
	public void signupTest() {
		org.testng.Reporter.log("sign up successfuly...",true);
	}
	
	@Test
	public void loginTest() {
		org.testng.Reporter.log("logged in successfully..",true);
	}
	@Test
	public void productAdd() {
		org.testng.Reporter.log("product add...",true);
	}
}
