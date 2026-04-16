package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(linkText = "Log out")
	private WebElement logoutLink;
	
	@FindBy(name = "q")
	private WebElement searchTF;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchButton;
	
	@FindBy(partialLinkText = "Shopping")
	private WebElement shoppingCartLink;

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getSearchTF() {
		return searchTF;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

	public WebElement getShoppingCartLink() {
		return shoppingCartLink;
	}
	
}
