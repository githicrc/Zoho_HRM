package zohomaven.ZohoMavenProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PeoplePage {

    WebDriver driver;
    WebDriverWait wait;

    public PeoplePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//img[@id='zpeople_userimage']")
    private WebElement profile;

    @FindBy(xpath="//a[text()='Sign Out']")
    private WebElement signout;

    @FindBy(xpath="//ul[@id='zp_maintabs']//li[@id='zp_maintab_onboarding']")
    private WebElement onboarding;

    @FindBy(id="addRecordButton")
    private WebElement addmember;

    @FindBy(xpath="//input[@name='Email_ID']")
    private WebElement emailField;

    @FindBy(xpath="//input[@name='First_Name']")
    private WebElement fname;

    @FindBy(xpath="//input[@name='Mobile']")
    private WebElement mobile;

    @FindBy(xpath="//input[@name='Last_Name']")
    private WebElement lname;

    @FindBy(xpath="//button[@id='zp_forms_add_btn']")
    private WebElement submit;

    @FindBy(xpath="//span[text()='Candidate Details']")
    private WebElement candidateDetails;

    public void Clickonboarding() {
        wait.until(ExpectedConditions.visibilityOf(onboarding));
        onboarding.click();
    }
    public void ClickProfile() 
    { wait.until(ExpectedConditions.visibilityOf(profile)); profile.click();
    }
    public void ClickSignOut()
    { wait.until(ExpectedConditions.visibilityOf(signout)); signout.click(); 
    }

    public void clickAddCandidate() {
        wait.until(ExpectedConditions.visibilityOf(addmember));
        addmember.click();
    }

    // ✅ FIXED
    public void enterEmailid(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailField));
        emailField.sendKeys(email);
    }

    public void enterFirstName(String firstname) {
        wait.until(ExpectedConditions.visibilityOf(fname));
        fname.sendKeys(firstname);
    }

    public void enterMobile(String mob) {
        wait.until(ExpectedConditions.visibilityOf(mobile));
        mobile.sendKeys(mob);
    }

    public void enterLatname(String lastname) {
        wait.until(ExpectedConditions.visibilityOf(lname));
        lname.sendKeys(lastname);
    }

    public void submit() {
        wait.until(ExpectedConditions.visibilityOf(submit));
        submit.click();
    }

    public String getCandidateMessage() {
        wait.until(ExpectedConditions.visibilityOf(candidateDetails));
        return candidateDetails.getText();
    }
}