package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver)
	{		
		super(driver);		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txteMail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txttelePhone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassWord;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtconfirmPassword;
	
	@FindBy(xpath="//label[normalize-space()='Yes']")
	WebElement chksubscribeYes;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkPrivacypolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btncontinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmationMessage;
	
	public void setFirstName(String fname)
	{
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		txtLastName.sendKeys(lname);
	}
	
	public void setEmail(String email) 
	{
		txteMail.sendKeys(email);
	}
	
	public void setTelephoneNO(String telno)
	{
		txttelePhone.sendKeys(telno);
	}
	public void setPassword(String pwd) 
	{
		txtpassWord.sendKeys(pwd);
	}
	
	public void setconfPassword(String pwd)
	{
		txtconfirmPassword.sendKeys(pwd);
	}
	
	public void checkSubscribe()
	{
		chksubscribeYes.click();
	}
	
	public void checkprivacyPolicy()
	{
		chkPrivacypolicy.click();
	}
	
	public void clickcontinue()
	{
		btncontinue.click();
	}
	
	//other button options if click method doesnt work
	
	//----------sol2
	//btnContinue.submit();
	//----------sol3
	//Actions act=new Actions (driver);
	//act.moveToElement(btnContinue).click().perform();
	//----------so14
	//JavascriptExecutor js=(JavascriptExecutor) driver;
	//js.executeScript("arguments[0].click();", btnContinue);
	//----------Sol 5
	//btnContinue.sendKeys (Keys.RETURN);
	//----------So16I
	//WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//mywait.until (ExpectedConditions.elementToBeClickable(btnContinue)).click();
	 
	
	public String getConfirmationmsg()
	{
		try {
				return(msgConfirmationMessage.getText());
			}catch(Exception e)
		{
				return(e.getMessage());
		}
	}


}
