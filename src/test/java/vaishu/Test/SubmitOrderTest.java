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

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class SubmitOrderTest extends BaseTest {
	
	String productName= "ADIDAS ORIGINAL";
	
		@Test(dataProvider="getData",groups= {"Purchase"})
 		public void submitOrder(HashMap<String,String>input) throws IOException
		
		{
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
		
		List<WebElement>products=productCatalogue.getProductList();
		
		productCatalogue.addProductToCart(input.get("productName"));
		
		CartPage cartPage=productCatalogue.gotoCartPage();
		
		Boolean match= cartPage.VerifyProductDisplay(input.get("productName"));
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
		public Object[][] getData() throws IOException
		
		{
			
			
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir") + "/src/test/java/vaishu/Data/PurchaseOrder.json");
			
			return new Object[][]  {{data.get(0)}, {data.get(1)}};
			
		}
		
		
		
		/* @DataProvider
		public Object[][] getData()
		{
			return new Object[][]  {{"guggilla15@gmail.com","Vaishu@123","ZARA COAT 3"}, {"test1507@gmail.com","Vaishu@123","ADIDAS ORIGINAL"}};
			
		}*/
		
		
		/*HashMap<String,String> map= new HashMap<String,String>();
		map.put("email", "guggilla15@gmail.com");
		map.put("password","Vaishu@123");
		map.put("productName", "ZARA COAT 3");
		
		HashMap<String,String> map1= new HashMap<String,String>();
		map1.put("email", "test1507@gmail.com");
		map1.put("password","Vaishu@123");
		map1.put("productName", "ADIDAS ORIGINAL");*/

		
	}


