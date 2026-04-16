package data_driven;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.Resusebal;

public class Learning_excel {
		@Test
	public void registerTest() throws Exception{
//	create a java Representation object for external file
	FileInputStream fis = new FileInputStream("./src/test/resources/test_Script_Data.xlsx");
	
//	open workbook in read mode 
	Workbook book = WorkbookFactory.create(fis);
	
//	Navigate to sheet by its name 
	Sheet sheet = book.getSheet("D_W_S_reg_Data");
	
//	Navigate to row by using index
	Row row = sheet.getRow(1);
	
//	navigate to the cell by using index
	Cell cell = row.getCell(0);
	
//	fetch the data from the cell
	String gender = cell.toString();
	String first_name = row.getCell(1).getStringCellValue();
	String last_name = row.getCell(2).getStringCellValue();
	String Email = row.getCell(3).toString();
	String password = row.getCell(4).toString();
	String confirmPassword = row.getCell(5).toString();
	
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(Resusebal.getproperty("url"));
	
	driver.findElement(By.linkText("Register")).click();
//	Thread.sleep(2000);
	if (gender.equalsIgnoreCase("male")) {
		driver.findElement(By.id("gender-male")).click();
	}
	else {
		driver.findElement(By.id("gender-female")).click();
	}
	
	driver.findElement(By.id("FirstName")).sendKeys(first_name);
	driver.findElement(By.id("LastName")).sendKeys(last_name);
	driver.findElement(By.id("Email")).sendKeys(Email);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
	driver.findElement(By.id("register-button")).click();
	
	}
	
}
