package vaishu.pageObjects;


import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vaishu.AbstractCompenents.AbstractCompenent;

public class CartPage extends AbstractCompenent{
	
	WebDriver driver;
	// new comment to see cicd is working
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	
	@FindBy(css=".cart h3")
	List<WebElement> productTitles;
	
	
	
	public boolean VerifyProductDisplay(String productName) {
		
		
		Boolean match=productTitles.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckOutPage goToCheckout()
	{
		waitForWebElementToAppear(checkoutEle);
		checkoutEle.click();
		CheckOutPage checkoutPage= new CheckOutPage(driver);
		return checkoutPage;
	}

}
	
	
	
	
	
	

