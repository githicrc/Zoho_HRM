package zohomaven.ZohoMavenProject;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ExcelUtils;
import utility.RetryLogic;

public class TC_4_AddCandidate extends BaseClass{
	@DataProvider(name="CandidateData")
	public Object[][] getCandidateData() throws Exception {

	    String filePath = System.getProperty("user.dir") + "/testData/ZohoTestData.xlsx";
	    ExcelUtils.loadExcel(filePath, "candidate data");

	    int rowCount = ExcelUtils.getRowCount();

	    List<Object[]> dataList = new ArrayList<>();

	    for (int i = 1; i < rowCount; i++) {

	        String username = ExcelUtils.getCellData(i, 0);
	        String password = ExcelUtils.getCellData(i, 1);
	        String email = ExcelUtils.getCellData(i, 2);
	        String firstname = ExcelUtils.getCellData(i, 3);
	        String lastname = ExcelUtils.getCellData(i, 4);
	        String mobile = ExcelUtils.getCellData(i, 5);

	        // skip empty rows
	        if (username.isEmpty() || email.isEmpty()) continue;

	        dataList.add(new Object[]{username, password, email, firstname, lastname, mobile});
	    }

	    ExcelUtils.closeExcel();

	    return dataList.toArray(new Object[0][0]);
	}
	@Test(dataProvider="CandidateData", retryAnalyzer=RetryLogic.class)
	public void addNewCandidate(String username, String password,
	                            String email, String firstname,
	                            String lastname, String mobile)
{
		Reporter.log("Browser and URL launched successfully");	
		ZohoPeopleHomePage ZohoPeopleHomePage=new ZohoPeopleHomePage(driver);
		ZohoPeopleHomePage.clickSignIn();
		LoginPage LoginPage=new LoginPage(driver);
		
		LoginPage.enterUsername(username);
		LoginPage.clickNext();
		LoginPage.enterPassword(password);
		LoginPage.clickSignInForLogin();
		PeoplePage PeoplePage=new PeoplePage(driver); 
		PeoplePage.Clickonboarding();
		PeoplePage.clickAddCandidate();
		PeoplePage.enterEmailid(email);
		PeoplePage.enterFirstName(firstname);
		PeoplePage.enterMobile(mobile);
		PeoplePage.enterLatname(lastname);
		PeoplePage.submit();
		String candidateaddmsg = PeoplePage.getCandidateMessage();
		Assert.assertEquals(candidateaddmsg, "Candidate Details");

}
}
