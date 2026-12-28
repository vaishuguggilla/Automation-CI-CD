package vaishu.Test;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import vaishu.TestComponents.BaseTest;
import vaishu.pageObjects.CartPage;
import vaishu.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	
	    @Test(groups = {"ErrorHandling"}, retryAnalyzer = vaishu.TestComponents.Retry.class)
		public void LoginErrorValidation() throws IOException
		{
			
	        landingPage.loginApplication("test1507@gmail.com", "Vaishu7@123");
	        Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());
		}
		
		
		@Test
		public void ProductErrorValidation() throws IOException
		{
		
		String productname= "ADIDAS ORIGINAL"; 
		ProductCatalogue productCatalogue=landingPage.loginApplication("guggilla15@gmail.com", "Vaishu@123");
		List<WebElement>products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productname);
		CartPage cartPage=productCatalogue.gotoCartPage();
		Boolean match= cartPage.VerifyProductDisplay("ADIDAS ORIGINAL2"); 
		Assert.assertFalse(match);
		
		
		
		
		
		}
		
	}


