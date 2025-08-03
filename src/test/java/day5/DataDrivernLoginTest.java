package day5;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DataDrivernLoginTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String excelpath ="C:\\Users\\harin\\eclipse-workspace\\Feb_17th_selenium\\Files\\Excelrfruit.xlsx";
		Excel_Util excelUtil = new Excel_Util(excelpath,"sheet1"); 
		for(int i =1;i<=excelUtil.getRowCount();i++)
		
		{
      String email = excelUtil.getCellData(i, 0);
      String password = excelUtil.getCellData(i, 1);
      WebElement emailField = driver.findElement(By.id("Email"));
      emailField.clear();
      emailField.sendKeys(email);
      WebElement passwordField = driver.findElement(By.id("Password"));
      passwordField .clear();
      passwordField .sendKeys(email);
      
      WebElement loginButton = driver.findElement(By.xpath("//a[@class='ico-login']"));
      loginButton.click();
      
      
	}
		Thread.sleep(5000);
		driver.quit();

}
}
