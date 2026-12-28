package vaishu.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vaishu.AbstractCompenents.AbstractCompenent;

public class ProductCatalogue extends AbstractCompenent {
	
	WebDriver driver;
	
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	
	By productBy = By.cssSelector(".mb-3");
	By addToCart= By.cssSelector(".card-body button:last-of-type");
	By toastMessage= By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList(){
		waitForElementToAppear(productBy);
		return products;	
	}
	/*public WebElement getProductByName(String productName){
		
	    WebElement prod =products.stream().filter
	    		(product-> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
	    return prod;
	    
	  
	}*/
	public WebElement getProductByName(String productName) {
	    waitForElementToAppear(By.cssSelector(".mb-3"));
	    return products.stream()
	            .filter(p -> p.findElement(By.cssSelector("b")).getText().trim().equalsIgnoreCase(productName.trim()))
	            .findFirst()
	            .orElseThrow(() -> new RuntimeException("Product not found on page: '" + productName + "'"));
	}
	
	public void addProductToCart(String productName) {
		WebElement prod= getProductByName(productName);
		prod.findElement(addToCart).click();
		presenceOfElement(toastMessage);
		invisibilityOfElement(spinner);
	}
	
	
	
	
	
	
	
	
	
}
