package vaishu.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import vaishu.TestComponents.BaseTest;
import vaishu.pageObjects.CartPage;
import vaishu.pageObjects.CheckOutPage;
import vaishu.pageObjects.ConfirmationPage;
import vaishu.pageObjects.LandingPage;
import vaishu.pageObjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;

	@Given("I landed on ecomerce page")
	public void I_landed_on_ecomerce_page() throws IOException {
		landingPage = launchApplication();

	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = landingPage.loginApplication(username, password);
	}

	@When("^Add product (.+) to cart$")
	public void add_product_to_cart(String productName) {

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(productName);
	}

	@And("^checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		CartPage cartPage = productCatalogue.gotoCartPage();

		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);

		CheckOutPage CheckOutPage = cartPage.goToCheckout();

		CheckOutPage.SelectCountry("india");
		confirmationPage = CheckOutPage.submitOrder();
	}

	@Then("{string} message is displayed on ConfirmationPage")

	public void message_displayed_on_confirmationPage(String string) {

		String confMsg = confirmationPage.getConfirmationMessage();

		Assert.assertTrue(confMsg.equalsIgnoreCase(string));

		driver.close();

	}

	@Then("{string} message is displayed")
	public void error_message_is_displayed(String errormsg)

	{
		Assert.assertEquals(errormsg, landingPage.getErrorMessage());
		
		driver.close();

	}

}
