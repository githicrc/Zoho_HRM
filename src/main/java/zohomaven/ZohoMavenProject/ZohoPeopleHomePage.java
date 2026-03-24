package zohomaven.ZohoMavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ZohoPeopleHomePage {
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

    public ZohoPeopleHomePage(WebDriver driver)
    {
            PageFactory.initElements(driver, this);
    }
    @FindBy(className="zgh-login")
    private WebElement signIn;
    
    public void clickSignIn()
    {
    	wait.until(ExpectedConditions.visibilityOf(signIn));
    	signIn.click();
    }
    
}
