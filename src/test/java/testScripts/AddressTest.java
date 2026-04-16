package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.BaseTest;
import genericUtility.Resusebal;
import genericUtility.WebDriver_Utitlity;

public class AddressTest extends BaseTest{
	
	@DataProvider
	public String[][] AddressData() {
		return Resusebal.getMultipleDataFromExcel("Address");
	}
	@Test(priority = 1,dataProvider = "AddressData")
	public void addAddressTest(String f,String l ,String E,String comp, String City, String Add,String pin,String No) {
		driver.findElement(By.xpath("//div[@class='column my-account']/descendant::a[text()='Addresses']")).click();
		driver.findElement(By.xpath("//input[@value='Add new']")).click();
	
		
		driver.findElement(By.id("Address_FirstName")).sendKeys(f);
		driver.findElement(By.id("Address_LastName")).sendKeys(l);
		driver.findElement(By.id("Address_Email")).sendKeys(E);
		driver.findElement(By.id("Address_Company")).sendKeys(comp);
		WebElement country = driver.findElement(By.id("Address_CountryId"));
		WebDriver_Utitlity.SelectOptionFromDropdown(country, "India");
		driver.findElement(By.id("Address_City")).sendKeys(City);
		driver.findElement(By.id("Address_Address1")).sendKeys(Add);
		driver.findElement(By.id("Address_ZipPostalCode")).sendKeys(pin);
		driver.findElement(By.id("Address_PhoneNumber")).sendKeys(No);
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		WebDriver_Utitlity.takescreenshot(driver,"add-address");
		
	}
	@Test(priority = 2,dataProvider = "AddressData")
	public void updateAddresTest(String f,String l ,String E,String comp, String City, String Add,String pin,String No)
	{
		driver.findElement(By.xpath("//div[@class='column my-account']/descendant::a[text()='Addresses']")).click();
		driver.findElement(By.xpath("//input[@value='Edit']")).click();
		driver.findElement(By.id("Address_FirstName")).sendKeys(f);
		driver.findElement(By.id("Address_LastName")).sendKeys(l);
		driver.findElement(By.id("Address_Email")).sendKeys(E);
		driver.findElement(By.id("Address_Company")).sendKeys(comp);
		WebElement country = driver.findElement(By.id("Address_CountryId"));
		WebDriver_Utitlity.SelectOptionFromDropdown(country, "India");
		driver.findElement(By.id("Address_City")).sendKeys(City);
		driver.findElement(By.id("Address_Address1")).sendKeys(Add);
		driver.findElement(By.id("Address_ZipPostalCode")).sendKeys(pin);
		driver.findElement(By.id("Address_PhoneNumber")).sendKeys(No);
		driver.findElement(By.xpath("//input[@value='Save']")).click();
//		WebDriver_Utitlity.takescreenshot(driver,"add-address");
		
	}
	
	@Test(priority = 3)
	public void removeAddressTest() {
		driver.findElement(By.xpath("//div[@class='column my-account']/descendant::a[text()='Addresses']")).click();
		driver.findElement(By.xpath("//input[@value='Delete']")).click();
		driver.switchTo().alert().accept();
	}
}
