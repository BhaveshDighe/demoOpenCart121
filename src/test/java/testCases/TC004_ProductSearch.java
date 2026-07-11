package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.searchPage;
import testBase.BaseClass;

public class TC004_ProductSearch extends BaseClass{

	@Test(groups= {"master"})
	public void verify_productSearch() throws InterruptedException
	{
		logger.info("Started TC004_productSearch");
		try
		{
		HomePage hm=new HomePage(driver);
		hm.enterProductName("Mac");
		
		hm.clickSearch();
		
		searchPage sp=new searchPage(driver);
		sp.isProductExist("MacBook");
		
		Assert.assertEquals(sp.isProductExist("MacBook"), true);
		}
		catch (Exception e)
		{
			Assert.fail();
		}
		logger.info("Finished TC004_ProductSearch");
	}
}
