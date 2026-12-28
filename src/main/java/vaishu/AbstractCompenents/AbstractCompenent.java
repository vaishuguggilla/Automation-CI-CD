package vaishu.AbstractCompenents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import vaishu.pageObjects.CartPage;

public class AbstractCompenent {
	
	WebDriver driver;
	public AbstractCompenent(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	 
	@FindBy(css="button[routerlink='/dashboard/cart']")
	WebElement viewcart;
	
	@FindBy(css="button[routerlink='/dashboard/myorders']")
	WebElement orderHeader; 

	
	
	
	public void waitForWebElementToAppear(WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void waitForElementToAppear(By findBy) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
		}
	public void presenceOfElement(By findBy) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(findBy));
	}
	

	public void invisibilityOfElement(WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
		}
	public CartPage gotoCartPage() {
		
		viewcart.click();
		CartPage cartPage =new CartPage(driver);
		return cartPage;
		
	}
	public OrderPage gotoOrderPage()
	{
		orderHeader.click();
		OrderPage orderPage =new OrderPage(driver);
		return orderPage;
	}
	public void closeBrowser()
	{
		driver.quit();
	}
	
	
	}


