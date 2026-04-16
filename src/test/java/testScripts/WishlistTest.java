package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import genericUtility.BaseTest;
import genericUtility.WebDriver_Utitlity;

public class WishlistTest extends BaseTest {
	
	@Test(priority = 1)
	public void addToWishlistTest() {
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		driver.findElement(By.partialLinkText("50's Rockabilly Polka Dot")).click();
		driver.findElement(By.id("add-to-wishlist-button-5")).click();
		driver.findElement(By.linkText("Wishlist")).click();
		WebDriver_Utitlity.takescreenshot(driver,"addToWishlistTest");
	}
	
	@Test(priority = 2)
	public void updateToWishlistTest() {
		driver.findElement(By.linkText("Wishlist")).click();
		WebElement qty = driver.findElement(By.xpath("//input[@class='qty-input']"));
		qty.clear();
		qty.sendKeys("10");
		driver.findElement(By.xpath("//input[@value='Update wishlist']")).click();
	}
	
	@Test(enabled = false)
	public void removeFromWishlistTest() {
		driver.findElement(By.linkText("Wishlist")).click();
		driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
		driver.findElement(By.xpath("//input[@value='Update wishlist']")).click();
	}
	
	@Test(priority = 3)
	public void addToCartFromWishlistTest() {
		driver.findElement(By.linkText("Wishlist")).click();
		driver.findElement(By.xpath("//input[@name='addtocart']")).click();
		driver.findElement(By.xpath("//input[@name='addtocartbutton']")).click();
	}
	
	@Test(enabled = false)
	public void emailToFrndFromWishlistTest() {
		driver.findElement(By.linkText("Wishlist")).click();
		driver.findElement(By.xpath("//input[@value='Email a friend']")).click();
		driver.findElement(By.id("FriendEmail")).sendKeys("akonwork05@gmail.com");
		driver.findElement(By.id("PersonalMessage")).sendKeys("By for my girlFriend");
		driver.findElement(By.xpath("//input[@name='send-email']")).click();
	}
}
