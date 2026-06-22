package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	//this is the constructor, cunstructor name should be same as class name
	//by creating this constructor with super keyword we can invoke basepage basepage constructor
	
	public HomePage(WebDriver driver)
	{		
		super(driver);	//by using super we are poiting to parent class that is BasePage	
	}
	
	
	@FindBy(xpath="//span[@class='caret']")
	WebElement lnkmyaccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
	public void clickMyAccount()
	{
		lnkmyaccount.click();
	}
	
	public void clickRegister()
	{
		lnkRegister.click();
	}
	
	public void clickLogin()
	{
		lnkLogin.click();
	}
}
