package zohomaven.ZohoMavenProject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	    WebDriver driver;
	    WebDriverWait wait;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        PageFactory.initElements(driver, this);
	    }
    @FindBy(id="login_id")
    private WebElement username;
    
    @FindBy(id="nextbtn")
    private WebElement next;
    
    @FindBy(id="password")
    private WebElement password;
    @FindBy(xpath="//div[@class='fielderror errorlabel']")
    private WebElement errormsg;
   
    
  
    
    
    @FindBy(xpath="//button[@id='nextbtn']//span[text()='Sign in']")
    private WebElement signinb;
  
    public void enterUsername(String vusername) {
        wait.until(ExpectedConditions.visibilityOf(username));
        username.sendKeys(vusername);
    }

    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(next));
        next.click();
    }

    public void enterPassword(String vpassword) {
        wait.until(ExpectedConditions.visibilityOf(password));
       
        password.sendKeys(vpassword);
      
    }
    public void enterIncorrectPassword(String ivpassword) {
        wait.until(ExpectedConditions.visibilityOf(password));
        password.sendKeys(ivpassword);
      
    }

    public void clickSignInForLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signinb));
        signinb.click();
    }
    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errormsg));
        return errormsg.getText();
    }
    
    
   
		

    
}
