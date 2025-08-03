package day5;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowsers {
	

WebDriver driver;

@Test
@Parameters("browsers")
public void verifyPage(String browserName) throws InterruptedException 
{
    if (browserName.equalsIgnoreCase("chrome")) 
    {
        driver = new ChromeDriver();
    } 
    else if (browserName.equalsIgnoreCase("edge"))
    {
        driver = new EdgeDriver();
    }

    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com");
    Thread.sleep(5000);
}
	

}
