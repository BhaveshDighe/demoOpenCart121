package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

//we have created pageobjects where we have created page factory object so this page factory we will use in every page objects classes
//this is reusability inheritance
public class BasePage {

	WebDriver driver;
	
	// this constructor is exended in every page
	public BasePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}	
}
