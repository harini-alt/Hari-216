package day5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Complete_Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriver driver;
         driver = new EdgeDriver();
         driver.manage().window().maximize();
         driver.get("https://demo.guru99.com/test/web-table-element.php");
         WebElement tab = driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/"));
         List<WebElement> rowtab = tab.findElements(By.tagName("tr"));
         int rowcount = rowtab.size();
         {
        	 for(int row = 0;row<rowcount;row++)
       // List<WebElement> coltab = rows.get(row).findElements(By.tagName("td"));
             int columnCount = tab.Size();
             
             for (int col = 0; col < columnCount; col++) {
                 String text = tab.get(col).getText();
                 System.out.print("  "  +text);
             }
             System.out.println();
         }
     
     }
 

         

	}



