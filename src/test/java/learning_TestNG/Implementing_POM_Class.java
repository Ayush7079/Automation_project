package learning_TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.Resusebal;
import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.SearchPage;
import objectRepository.WelcomePage;

public class Implementing_POM_Class {
	@Test
	public void addToCartTest() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(Resusebal.getproperty("url"));
		
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailTF().sendKeys(Resusebal.getproperty("email"));
		lp.getPasswordTF().sendKeys(Resusebal.getproperty("pass"));
		lp.getLoginButton().click();
		
		HomePage hp = new HomePage(driver);
		hp.getSearchTF().sendKeys("laptop");
		hp.getSearchButton().click();
		
		SearchPage sp = new SearchPage(driver);
		sp.getAddToCartButton().click();
		hp.getShoppingCartLink().click();
		
		CartPage cp = new CartPage(driver);
		Assert.assertEquals(cp.getProductName().getText().contains("Laptop"), true);
		
		Thread.sleep(2000);
		hp.getLogoutLink().click();
		driver.quit();
	}
}
