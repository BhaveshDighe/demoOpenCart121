package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Login_Page;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;
/* Data is valid - login success -test pass -logout
 * 				   login Failed - test fail
 * 
 * data is inValid - login Success - test fail - logout
 * 					 LOgin failed - test pass
 */
public class TC003_loginDDT extends BaseClass{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DataDriven")//getting data providers from different class thts why used dataProviderClass=DataProviders.class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("TC003_loginDDT started");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		Login_Page lp=new Login_Page(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e)
		{
			Assert.fail();
			
		}
		logger.info("TC003_loginDDT ended");
		
		
	}
}
