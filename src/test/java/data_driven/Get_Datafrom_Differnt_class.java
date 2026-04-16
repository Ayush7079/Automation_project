package data_driven;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.Resusebal;
import genericUtility.WebDriver_Utitlity;

public class Get_Datafrom_Differnt_class {
	@Test
	public void loginTest() throws Exception {

	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(Resusebal.getproperty("url"));
	
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys(Resusebal.getproperty("Email"));
	driver.findElement(By.id("Password")).sendKeys(Resusebal.getproperty("Pass"));
	
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	
	
	driver.quit();
	}
}
