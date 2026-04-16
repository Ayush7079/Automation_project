package data_driven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Properties_file {
	
	@Test
	public void loginTest() throws Exception {
//	create a java representation object for External file
	FileInputStream fis  =	new FileInputStream("./src/main/resources/commonData.properties");
	
//	create an object of a properties class
	Properties prop = new Properties();
	
//	load the file from fis object to properties object
	
	prop.load(fis);

//	fetch the data from properties file
	String url = prop.getProperty("url");     // by using keyword
	String Email= prop.getProperty("Email");	// by using keyword 
	String Pass = prop.getProperty("Pass");			//by using keyword
	
//	
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	driver.get(url);
//	
//	driver.findElement(By.linkText("Log in")).click();
//	driver.findElement(By.id("Email")).sendKeys(Email);
//	driver.findElement(By.id("Password")).sendKeys(Pass);
//	
//	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	
	
	}
	
}
