package day5;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Login_page{
	
	

	    WebDriver driver;

	    @FindBy(id = "Email")
	    private WebElement emailInput;

	    @FindBy(id = "Password")
	    private WebElement passwordInput;

	    @FindBy(xpath = "//input[@value='Log in']")
	    private WebElement loginButton;

	    public Login_page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void enterEmail(String email) {
	        emailInput.clear();
	        emailInput.sendKeys(email);
	    }

	    public void enterPassword(String password) {
	        passwordInput.clear();
	        passwordInput.sendKeys(password);
	    }

	    public void clickLogin() {
	        loginButton.click();
	    }
	}


