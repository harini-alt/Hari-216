package day5;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class naukriTesting {

	    WebDriver driver;

	    @BeforeClass
	    public void setup() {
	        
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	    }

	    @Test
	    public void loginTest() throws InterruptedException {
	    	driver.get("https://www.naukri.com/nlogin/login");

            // Step 2: Login
            driver.findElement(By.cssSelector("input#usernameField")).sendKeys("Navadish167@gmail.com");
            driver.findElement(By.cssSelector("input#passwordField")).sendKeys("123456");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
	    }
	    @AfterClass
	    public void teardown() {
	       
	            driver.quit();
	        }
	    }
	    
	

	