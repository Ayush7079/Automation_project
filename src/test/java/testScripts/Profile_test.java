package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import genericUtility.BaseTest;

public class Profile_test extends BaseTest{
		
	@Test(priority = 1)
	public void updateProfileInfoTest() {
		driver.findElement(By.xpath("(//a[@class='account'])[1]")).click();
		 driver.findElement(By.id("gender-female")).click();
		 WebElement FirstName = driver.findElement(By.id("FirstName"));
		 FirstName.clear();
		 FirstName.sendKeys("lakshmi");
		 WebElement LastName = driver.findElement(By.id("LastName"));
		 LastName.clear();
		 LastName.sendKeys("Kumari");
		 //driver.findElement(By.name("save-info-button")).click();
	}
	
	@Test(enabled = false)
	public void UpdatePasswordTest() {
		
	}
}
