package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataAnnotationsexample {

	
		
		WebDriver  driver;
		@Test()
		
		public void logintopage(String username,String password) throws InterruptedException
		{
	     driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/login");
	     driver.findElement(By.name("Email")).sendKeys(username);
		 driver.findElement(By.name("Password")).sendKeys(password);
	     Thread.sleep(5000);
	     driver.quit();


	}
		
@DataProvider(name="automationdata")
public Object[][] passdata()

{
	Object [][] data = new Object[4][2];
	

	data[0][0] = "admin1";
	data[0][1] = "admin2";
	
	data[1][0] = "admin3";
	data[1][1] = "admin1";
	
	data[2][0] = "admin4";
	data[2][1] = "admin1";
	
	data[3][0] = "admin5";
	data[3][1] = "admin1";
	
	return data;
	
}
	
}


