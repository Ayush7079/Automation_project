package genericUtility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

public class WebDriver_Utitlity {
	
	
//	for taking screenshot of webdriver 
	public static void takescreenshot(WebDriver driver ,String name ) {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/screenshot/"+name+Java_utility.GeneratenewName()+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	for taking screenshot of webElement
	public static void takescreenshot(WebElement element,String name) {
		File src = element.getScreenshotAs(OutputType.FILE);		
		
		File dest = new File("./src/test/resources/screenshot/"+name+Java_utility.GeneratenewName()+".png");
		
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
//	for switch to window by fetching title
	public static void switchToWindowByTitle(WebDriver driver , String title) {
		
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		for (String id : allIds) {
			
			if (driver.getTitle().contains(title)) {
				driver.switchTo().window(id);
				break;
			}
			
		}
	}
	
	
//	for switching to window by fetching url  
	public static void switchTowindowByUrl(WebDriver driver, String url) {
		
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		for (String id : allIds) {
			
			if (driver.getCurrentUrl().contains(url)) {
				driver.switchTo().window(id);
				break;
			}
			
		}
	}
	
	
	public static void SelectOptionFromDropdown(WebElement element ,String option) {
		
		Select sel = new Select(element);
		sel.selectByContainsVisibleText(option);
		
	}
	
	
	
public static void deSelectOptionFromDropdown(WebElement element ,String option) {
		
		Select sel = new Select(element);
		if (sel.isMultiple()) {
			sel.selectByContainsVisibleText(option);
		}else {
			Reporter.log("its not possible",true);
//			throw new notpossibleException("this is not a multiple dropdown") ;
				
			
		}		
	}


public static void clickByjs(WebDriver driver ,WebElement element ) {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("agrument[0].click()", element);
}







public static void enterDataByJS(WebDriver driver, WebElement element,String data) {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("agrument[0].value='"+data+"'", element);
}



public static void ScrollByjs(WebDriver driver , WebElement element,String Position) {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	if (Position.equals("top")) {
		js.executeScript("agrument[0].scrollIntoView(true)", element);	
	}
	else {
		js.executeScript("agrument[0].scrollIntoView(false)", element);
	}
}
	

}
