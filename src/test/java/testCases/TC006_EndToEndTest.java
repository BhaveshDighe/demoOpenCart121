package testCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.Login_Page;
import pageObjects.MyAccountPage;
import pageObjects.searchPage;
import pageObjects.shoppingcartpage;
import testBase.BaseClass;

public class TC006_EndToEndTest extends BaseClass{
	
	@Test(groups= {"master"})
	public void endToEndTest() throws InterruptedException
	{
		SoftAssert Assert=new SoftAssert();
		
		//Clicking on register button
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		//Registering a user
		AccountRegistrationPage arp=new AccountRegistrationPage(driver);
		arp.setFirstName(randomString().toUpperCase());
		arp.setLastName(randomString().toUpperCase());		
		arp.setEmail(randomString()+"@gmail.com");
		arp.setTelephoneNO(randomNumber());
		
		String pass=randomString();
		arp.setPassword(pass);
		arp.setconfPassword(pass);
		arp.checkSubscribe();
		arp.checkprivacyPolicy();
		arp.clickcontinue();
		
		String confmsg=arp.getConfirmationmsg();
		System.out.println(confmsg);
		
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	
		//Clicking logout after register
		MyAccountPage map=new MyAccountPage(driver);
		map.clickLogout();
		
		//clicking login
		hp.clickMyAccount();
		hp.clickLogin();
		
		//entering login details
		Login_Page lp=new Login_Page(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		System.out.println("Going to my Account" +map.isMyAccountPageExists());
		Assert.assertEquals(map.isMyAccountPageExists(), true);

		System.out.println("Searchig product and adding to the cart");
		hp.enterProductName(p.getProperty("searchProductName"));
		hp.clickSearch();
		
		searchPage sp=new searchPage(driver);
		if(sp.isProductExist(p.getProperty("searchProductName")))
		{
			sp.selectProduct("searchProductName");
			sp.setQuantity("2");
			sp.clickAddToCart();
		}
		
		shoppingcartpage scp=new shoppingcartpage(driver);
		scp.clickToNavigateCart();
		scp.clickViewCart();
		
		String totalPrice=scp.getTotalPrice();
		System.out.println("total price is"+totalPrice);
		Assert.assertEquals(totalPrice, "$123.20");
		
		scp.clickCheckout();
	}
}
