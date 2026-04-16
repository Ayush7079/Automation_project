package learning_TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Learning_ExtentReport {
	
	@Test
	public void loginTest() {
//		create a coach to save the report 
		ExtentSparkReporter Spark = new ExtentSparkReporter("./src/test/resources/reports/loginreport.html");
//		create an engine 
		ExtentReports Reports = new ExtentReports();
//		we are binding the coach and engine together -> engine first followed by coach
		Reports.attachReporter(Spark);
//		Start the engine ->Create an test Script
		ExtentTest test = Reports.createTest("loginTest");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com");
//		addtional information given to the report for customer Userfriendlness
		test.log(Status.INFO, "Demo web shop page is opend Successfully");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		String welcomePage = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(welcomePage,"Welcome page Successfully opend ");
		
		driver.findElement(By.linkText("Log in")).click();
		String loginpage = ts.getScreenshotAs(OutputType.BASE64);
		test.log(Status.INFO,"login page opend Successsfully");
		test.addScreenCaptureFromBase64String(loginpage,"login page Successfully displayed");
		
		driver.findElement(By.id("Email")).sendKeys("ayush7079@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Ayush123@gmail.com");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		test.log(Status.INFO, "user loged in Successfully");
		String user = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(user,"user logged in successfully");
		
		driver.findElement(By.linkText("Log out")).click();
		
		
		Reports.flush();
		driver.quit();
		
	}
}
