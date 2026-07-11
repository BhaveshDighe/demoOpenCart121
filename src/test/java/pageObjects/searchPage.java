package pageObjects;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class searchPage extends BasePage{
	
	public searchPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//*[@id='content']/div[2]//img")
	List<WebElement>searchProducts;
	
	@FindBy(xpath="//input[@id='input-quantity']")
	WebElement txtquantity;
	
	@FindBy(xpath="//button[@id='button-cart']")
	WebElement btnaddToCart;
	
	@FindBy(xpath="//div[contains (text(),'Success: You have added')]")
	WebElement confMsg;
	
	public boolean isProductExist(String ProductName)
	{
		boolean flag=false;
		for(WebElement products:searchProducts)
		{
			if(products.getAttribute("title").equals(ProductName))
			{
				flag=true;
				break;
			}
		}
		return flag;
	}
	
	public void selectProduct(String productName)
	{
		for(WebElement products:searchProducts)
		{
			if(products.getAttribute("title").equals(productName))
			{
				products.click();
			}
		}
	}
	
	public void setQuantity(String qty)
	{
		txtquantity.clear();
		txtquantity.sendKeys(qty);
	}
	
	public void clickAddToCart()
	{
		btnaddToCart.click();
	}
	
	public boolean checkConfMsg()
	{
		try
		{
			return confMsg.isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	

}
