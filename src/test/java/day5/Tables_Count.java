package day5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Tables_Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
        WebDriver driver;
         driver = new EdgeDriver();
        
        
            driver.manage().window().maximize();
            driver.get("https://demo.guru99.com/test/web-table-element.php");
            
           
            List<WebElement> cols = driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/thead/tr/th"));
            
           
            System.out.println("Number of columns: " + cols.size());
       
            
            driver.quit();
        }
    }


	


