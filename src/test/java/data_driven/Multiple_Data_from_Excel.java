package data_driven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.Resusebal;

public class Multiple_Data_from_Excel {
	
	WebDriver driver;
	
	
	@DataProvider(name = "register_data")
	public String[][] Data_provider() {
		
		return Resusebal.getMultipleDataFromExcel("D_W_S_multi_Data_reg");
    /*
		System.out.println(rows);
		System.out.println(cells);
	*/
	}
	
	@Test(dataProvider = "register_data")
	public void multiple_data_excel(String g ,String f, String l, String E, String P ,String Cp) throws Exception    {
		
	driver.findElement(By.linkText("Register")).click();
//	Thread.sleep(2000);
	if (g.equalsIgnoreCase("male")) {
		driver.findElement(By.id("gender-male")).click();
	}
	else {
		driver.findElement(By.id("gender-female")).click();
	}
	
	driver.findElement(By.id("FirstName")).sendKeys(f);
	driver.findElement(By.id("LastName")).sendKeys(l);
	driver.findElement(By.id("Email")).sendKeys(E+"yahoo.com");
	driver.findElement(By.id("Password")).sendKeys(P);
	driver.findElement(By.id("ConfirmPassword")).sendKeys(Cp);
	driver.findElement(By.id("register-button")).click();
	
	TakesScreenshot ts = (TakesScreenshot)driver;
	File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
	File file = new File("./ScreenShot/"+E +".png");
	FileHandler.copy(screenshotAs, file);
	driver.findElement(By.linkText("Log out")).click();	
   }
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(Resusebal.getproperty("url"));
	}
	
	@AfterTest
	public void end() {
		driver.quit();
	}
}
