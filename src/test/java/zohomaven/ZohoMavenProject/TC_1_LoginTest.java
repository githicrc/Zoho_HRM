package zohomaven.ZohoMavenProject;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ExcelUtils;
import utility.RetryLogic;

public class TC_1_LoginTest extends BaseClass{
	
		
	@DataProvider(name="LoginData")
	public Object[][] getLoginData() throws IOException {

	    String filePath = System.getProperty("user.dir") + "/testData/ZohoTestData.xlsx";
	    ExcelUtils.loadExcel(filePath, "valid login cred");

	    int rowCount = ExcelUtils.getRowCount();

	    // Use dynamic list instead of fixed array
	    List<Object[]> validData = new ArrayList<>();

	    for (int i = 1; i < rowCount; i++) {

	        String username = ExcelUtils.getCellData(i, 0);
	        String password = ExcelUtils.getCellData(i, 1);

	        // 🚫 Skip empty rows
	        if (username == null || username.trim().isEmpty() ||
	            password == null || password.trim().isEmpty()) {
	            continue;
	        }

	        validData.add(new Object[]{username, password});
	    }

	    ExcelUtils.closeExcel();

	    // Convert list to Object[][]
	    return validData.toArray(new Object[0][0]);
	}
		
		
	@Test(
		retryAnalyzer=RetryLogic.class,dataProvider = "LoginData")
 
	public void withValidCredentials(String username, String password)
{
		Reporter.log("Browser and URL launched successfully");	
		ZohoPeopleHomePage zohoPeopleHomePage=new ZohoPeopleHomePage(driver);
		zohoPeopleHomePage.clickSignIn();
		LoginPage loginPage=new LoginPage(driver);
		
		loginPage.enterUsername(username);
		loginPage.clickNext();
		loginPage.enterPassword(password);
		loginPage.clickSignInForLogin();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("Zoho People"));
		Assert.assertEquals(driver.getTitle(),"Zoho People","assertion failed");
}
}
