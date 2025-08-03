package day5;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class naukritest {
WebDriver driver;
	
	@BeforeSuite
	
	public void beforeSuite()
	{
	
	System.out.println("Starting the test suite");
	

}
@BeforeTest
	
	public void beforeTest()
	{
	
	System.out.println("opening the browser to test");
	
	}
@BeforeClass

public void setUpClass()
{

driver = new ChromeDriver();
driver.manage().window().maximize();


}
@BeforeMethod

public void loginTest1()
{

	 driver.get("https://www.naukri.com/nlogin/login");
	 System.out.println("Navigated to naukri");
	 
	 
}
	    



@Test(priority=1)
public void loginTest()
{
	 driver.findElement(By.cssSelector("input#usernameField")).sendKeys("Navadish167@gmail.com");
     driver.findElement(By.cssSelector("input#passwordField")).sendKeys("123456");
     driver.findElement(By.cssSelector("button[type='submit']")).click();
 }

@AfterMethod
public void afterMethod() 
{
System.out.println("Test method completed");
}

@AfterClass
public void tearDown()
{
if (driver != null) {
    driver.quit();
}
System.out.println("Closed the browser");
}

@AfterTest
public void afterTest() 
{
System.out.println("Test execution finished");
}

@AfterSuite
public void afterSuite() 
{
System.out.println("Test suite execution complete");
}
}




