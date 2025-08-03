package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class testNgtotal_demo {
	
	WebDriver driver;
	{
	driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/login");
	driver.manage().window().maximize();
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

}
	@Test(priority=1)
	public void login()
	{
       
        driver.findElement(By.id("Email")).sendKeys("Harini123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Test@123");
        driver.findElement(By.name("RememberMe")).click();
        driver.findElement(By.linkText("Log.in")).click();
	     
	}
	@Test(priority=2)
	public void UpdateAccountinfo()
	{
	driver.findElement(By.linkText("My account")).click();
	
	assert driver.getTitle().contains("Customer info");
	driver.findElement(By.id("gender-female")).click();

    
    driver.findElement(By.id("FirstName")).sendKeys("Harini");

    
    driver.findElement(By.id("LastName")).sendKeys("Tester");
    driver.findElement(By.xpath("//input[@name='save-info-button']")).click();

   
	
	
	
	
	
	}@Test(priority = 3)
	public void addNewAddress() {
	    driver.findElement(By.linkText("Addresses")).click();
	    driver.findElement(By.cssSelector("input.button-1.add-address-button")).click();

	    driver.findElement(By.id("Address_FirstName")).clear();
	    driver.findElement(By.id("Address_FirstName")).sendKeys("Harini");
	    driver.findElement(By.id("Address_LastName")).clear();
	    driver.findElement(By.id("Address_LastName")).sendKeys("Test");
	    new Select(driver.findElement(By.id("Address_CountryId"))).selectByVisibleText("India");
	    driver.findElement(By.id("Address_City")).sendKeys("Chennai");
	    driver.findElement(By.id("Address_Address1")).sendKeys("123 South Street");
	    driver.findElement(By.id("Address_ZipPostalCode")).sendKeys("600001");
	    driver.findElement(By.id("Address_PhoneNumber")).sendKeys("9876543210");

	    driver.findElement(By.cssSelector("input.button-1.save-address-button")).click();
	}
        

    @Test(priority = 4)
    public void addToCart() {
        driver.findElement(By.linkText("Books")).click();
        driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
        driver.findElement(By.linkText("Shopping cart")).click();

        assert driver.getTitle().contains("Shopping Cart");
    }

    @Test(priority = 5)
    public void changePassword() {
        driver.findElement(By.linkText("My account")).click();
        driver.findElement(By.linkText("Change password")).click();

        driver.findElement(By.id("OldPassword")).sendKeys("Test@123");
        driver.findElement(By.id("NewPassword")).sendKeys("11062011");
        driver.findElement(By.id("ConfirmNewPassword")).sendKeys("11062011");
        driver.findElement(By.cssSelector("input.button-1.change-password-button")).click();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }



	}

