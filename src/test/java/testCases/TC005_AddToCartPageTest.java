package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.searchPage;
import testBase.BaseClass;

public class TC005_AddToCartPageTest extends BaseClass{

	@Test(groups= {"master"})
	public void verify_addToCart()
	{
		logger.info("TC005 Started");
		
		try
		{
		HomePage hp=new HomePage(driver);
		
		hp.enterProductName("iPhone");
		hp.clickSearch();
		
		searchPage sp=new searchPage(driver);
		
		if(sp.isProductExist("iPhone"))
		{
			sp.selectProduct("iPhone");
			sp.setQuantity("2");
			sp.clickAddToCart();
		}
		Assert.assertEquals(sp.checkConfMsg(), true);
		
		}catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("TC005 End");
		
	}
}
