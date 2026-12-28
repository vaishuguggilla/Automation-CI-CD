package vaishu.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import vaishu.AbstractCompenents.AbstractCompenent;

public class CheckOutPage  extends AbstractCompenent{
	
	WebDriver driver;
	
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css="input[placeholder='Select Country']")
	private WebElement country;
	
	@FindBy(css=".action__submit")
	private WebElement submit;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	private WebElement selectCountry;
	
	private By results= By.cssSelector(".ta-results");
	
	public void SelectCountry(String countryName)
	{
		
		
		
		Actions a= new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
		submit.click();

	}
	public ConfirmationPage submitOrder()
	{
		 waitForWebElementToAppear(submit);
		submit.click();
		return new ConfirmationPage(driver);
		
	}
	
}
