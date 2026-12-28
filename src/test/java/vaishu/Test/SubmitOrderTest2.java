package vaishu.Test;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import vaishu.AbstractCompenents.OrderPage;
import vaishu.TestComponents.BaseTest;
import vaishu.pageObjects.CartPage;
import vaishu.pageObjects.CheckOutPage;
import vaishu.pageObjects.ConfirmationPage;
import vaishu.pageObjects.LandingPage;
import vaishu.pageObjects.ProductCatalogue;
import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubmitOrderTest2 extends BaseTest {

		String productName= "ZARA COAT 3";
	  
		@Test(groups= {"Purchase2"})
		
		public void submitOrder() throws IOException
		{
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("guggilla15@gmail.com","Vaishu@123");
		
		List<WebElement>products=productCatalogue.getProductList();
		
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage=productCatalogue.gotoCartPage();
		
		Boolean match= cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckOutPage CheckOutPage = cartPage.goToCheckout();
		
		CheckOutPage.SelectCountry("india");
		
		ConfirmationPage confirmationPage=CheckOutPage.submitOrder();
		
		String confMsg= confirmationPage.getConfirmationMessage();
		
		Assert.assertTrue(confMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		}
		
		
		
		@Test(dependsOnMethods= {"submitOrder"})
		public void OrderHistoryTest()
		
		{
			
			ProductCatalogue productCatalogue=landingPage.loginApplication("guggilla15@gmail.com", "Vaishu@123");
			OrderPage ordersPage=productCatalogue.gotoOrderPage();
			Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
		
		}
		
		@DataProvider
		public Object[][] getData()
		{
			return new Object[][]  {{"guggilla15@gmail.com","Vaishu@123","ZARA COAT 3"}, {"test1507@gmail.com","Vaishu@123","ADIDAS ORIGINAL"}};
			
		}
		
	}


