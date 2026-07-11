package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class shoppingcartpage extends BasePage{
	
	public shoppingcartpage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='cart']")
	WebElement btnCart;
	
	@FindBy(xpath="//strong[normalize-space()='View Cart']")
	WebElement btnViewCart;
	
	@FindBy(xpath="//div[@class='col-sm-4 col-sm-offset-8']/table/tbody/tr[4]/td[2]")
	WebElement lblTotalPrice;
	
	@FindBy(xpath="//a[@class='btn btn-primary']")
	WebElement btnCheckout;
	
	public void clickToNavigateCart()
	{
		btnCart.click();
	}
	
	public void clickViewCart()
	{
		btnViewCart.click();
	}
	
	public String getTotalPrice()
	{
		return lblTotalPrice.getText();
	}
	
	public void clickCheckout()
	{
		btnCheckout.click();
	}
}
