package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseTest;
import genericUtility.WebDriver_Utitlity;
@Listeners(genericUtility.Listener_implement.class)
public class CartTest extends BaseTest{
	
	@Test(priority = 1)
	public void addToCard() {
		Assert.assertEquals(driver.getCurrentUrl().contains("demowebshop"),true);
		driver.findElement(By.name("q")).sendKeys("laptop",Keys.ENTER);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		WebDriver_Utitlity.takescreenshot(driver,"addToCard");
		
	}
	@Test(priority = 2)
	public void updateCartTest() {
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		WebElement qty = driver.findElement(By.xpath("//input[contains(@name,\"itemquantity\")]"));
		qty.clear();
		qty.sendKeys("10");
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
	}
	@Test (priority = 3)
	public void removeFromCartTest() {
		driver.findElement(By.partialLinkText("Shopping")).click();
		driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();

	}
	
	@Test(enabled = false)
	public void shoppingTest() {
		driver.findElement(By.xpath("//input[@name='continueshopping']")).click();
	}
}
