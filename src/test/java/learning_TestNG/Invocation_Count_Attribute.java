package learning_TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import genericUtility.WebDriver_Utitlity;

public class Invocation_Count_Attribute {
	
	@Test//(invocationCount = 10)
	public void login() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("ayush123@gmail.com",Keys.TAB,"Ayushkumar");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Reporter.log("logged in successfully...",true);
		WebDriver_Utitlity.takescreenshot(driver, "login");
		Thread.sleep(1000);
		
		driver.quit();
	}
}
