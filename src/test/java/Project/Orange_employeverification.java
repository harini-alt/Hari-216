package Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Orange_employeverification {
	
	WebDriver driver;
@BeforeSuite
	
	public void beforesuite()
	{
	
	System.out.println("Before suite: Global setup");
	
	}
@BeforeClass

public void setUpClass()
{

driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
System.out.println("Browser Launched");

}
@AfterClass
public void tearDown()
{
if (driver != null) {
    driver.quit();
}
System.out.println("Closed the browser");
}
 
public void login(String username,String password)
{
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("admin123");
driver.findElement(By.cssSelector("button[type='submit']")).click();

}

public void logout() {
    try {
        // Click profile icon
        WebElement profileIcon = driver.findElement(By.cssSelector("span.oxd-userdropdown-tab"));
        profileIcon.click();

        // Click logout
        WebElement logoutLink = driver.findElement(By.xpath("//a[text()='Logout']"));
        logoutLink.click();
    } catch (Exception e) {
        System.out.println("Logout failed: " + e.getMessage());
    }
}

public void gotoemployeelist()
{
	driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
	driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
	
}
public boolean searchEmployee(String empName) {
    WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
    searchBox.clear();
    searchBox.sendKeys(empName);
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    try {
        return driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[contains(text(),'" + empName + "')]")).isDisplayed();
    } catch (Exception e) {
        return false;
    }
}
    
    @Test(priority=1,groups = {"smoke"})
    public void loginTest() {
        login("Admin", "admin123");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard") || driver.getTitle().contains("OrangeHRM"), "Login failed");
    }

    @Test(priority = 2, dependsOnMethods = {"loginTest"}, dataProvider = "employeeData", groups = {"regression"})
    public void verifyEmployee(String empName) {
        gotoemployeelist();
        boolean found = searchEmployee(empName);
        Assert.assertTrue(found, "Employee '" + empName + "' not found.");
    }
    @Test(priority = 3, dependsOnMethods = {"verifyEmployee"}, groups = {"sanity"})
    public void logoutTest() {
        logout();
        boolean isOnLoginPage = driver.getCurrentUrl().contains("auth/login");
        Assert.assertTrue(isOnLoginPage, "Logout was not successful.");
    }

    @DataProvider(name = "employeeData")
    public Object[][] employeeProvider() {
        return new Object[][] {
            {"John"},
            {"Linda "},
            {"Paul "}
        };
    }

    {
    	
    }
}


	


