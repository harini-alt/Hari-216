package day5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Executionprogram {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/login");
	     
	     Login_page loginpage = new Login_page(driver);
	     loginpage.enterEmail("test@excelr.com");
	     loginpage.enterPassword("hello");
	     loginpage.clickLogin();
	     Thread.sleep(5000);
	     driver.quit();

	}

}
