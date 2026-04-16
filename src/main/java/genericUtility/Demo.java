package genericUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
	@Test
		public void hello() throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.partialLinkText("BOOKS")).click();
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.id("products-orderby"));
			WebDriver_Utitlity.deSelectOptionFromDropdown(element, "Price: Low to High");
		}
}
