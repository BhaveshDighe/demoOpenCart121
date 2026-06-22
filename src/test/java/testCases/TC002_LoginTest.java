package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Login_Page;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{

	@Test(groups={"Sanity","Master"})
	public void loginTest() 
	{
		try {
		logger.info("Test TC002 is started"); //logger info coming from base class. it is a dispplay method only
		
		//Homepage
		HomePage hp=new HomePage(driver);		
		hp.clickMyAccount();
		hp.clickLogin();
	
		//LoginPage
		Login_Page lp=new Login_Page(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		//created myaccount object assigned in macc
		boolean targetPage=macc.isMyAccountPageExists();
		//Accesed isMyAccountPageExists method from macc object
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("TC002 finisher");
		
		
				
		
		
	}
}
