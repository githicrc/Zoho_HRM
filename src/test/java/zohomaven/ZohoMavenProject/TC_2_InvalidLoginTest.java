package zohomaven.ZohoMavenProject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utility.RetryLogic;
import utility.BaseClass;
import utility.ExcelUtils;

public class TC_2_InvalidLoginTest extends BaseClass{
	@DataProvider(name="LoginData")
	public Object[][] getLoginData() throws IOException {

	    String filePath = System.getProperty("user.dir") + "/testData/ZohoTestData.xlsx";
	    ExcelUtils.loadExcel(filePath, "invalid login cred");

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
		
			@Test(retryAnalyzer=RetryLogic.class,dataProvider = "LoginData")
		 
			public void withInValidCredentials(String username,String password) 
		{
				Reporter.log("Browser and URL launched successfully");	
				ZohoPeopleHomePage ZohoPeopleHomePage=new ZohoPeopleHomePage(driver);
				ZohoPeopleHomePage.clickSignIn();
				LoginPage LoginPage=new LoginPage(driver);
			
				LoginPage.enterUsername(username);
				LoginPage.clickNext();
				LoginPage.enterIncorrectPassword(password);
				LoginPage.clickSignInForLogin();
				String actualError = LoginPage.getErrorMessage();
				Assert.assertEquals(actualError, "Incorrect password. Please try again.");
		}
		

}

