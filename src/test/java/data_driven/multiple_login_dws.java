package data_driven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.Resusebal;

public class multiple_login_dws {
	@DataProvider
	public String[][] Dataprovider(){
//		return Resusebal.getMultipleDataFromExcel("D_W_S_multi_login_Data");
		return Resusebal.getMultipleDataFromExcel("Multiple_login_Data");
		
	}
	

	@Test(dataProvider = "Dataprovider")
	public void loginTest(String Email,String Pass) throws Exception {

	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(Resusebal.getproperty("url"));
	
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys(Email);
	driver.findElement(By.id("Password")).sendKeys(Pass);
	
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	
	driver.quit();
	}
}
