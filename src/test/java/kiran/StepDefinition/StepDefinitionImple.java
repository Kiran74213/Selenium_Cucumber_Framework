package kiran.StepDefinition;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import kiran.TestComponents.BaseTest;
import kiran.pageObjects.CartPage;
import kiran.pageObjects.CheckOutPage;
import kiran.pageObjects.ConfirmationPage;
import kiran.pageObjects.LandingPage;
import kiran.pageObjects.ProductCatalouge;

public class StepDefinitionImple extends BaseTest{
	
	public LandingPage landingPageObj;
	public ProductCatalouge productCatalougeObj;
	public CartPage cartPageObj;
	public CheckOutPage checkOutPageObj;
	public ConfirmationPage confirmationPageObj;
	
	@Given("I landed the Ecommerce Page")
	public void I_landed_the_Ecommerce_Page() throws IOException {
		
		landingPageObj = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password) {
		
		landingPageObj.loadingApplication(username, password);
	}
	
	@When("^I add product (.+) to cart$")
	public void I_add_product_to_chart(String productName){
		productCatalougeObj = new ProductCatalouge(driver);
		productCatalougeObj.addProductToCart(productName);
		productCatalougeObj.addToCart();
	}
	
	@And("^Checkout (.+) and submit order")
	public void checkout_and_submit_order(String productName) {
		
		cartPageObj = new CartPage(driver);
		Boolean chaeckMatch = cartPageObj.VerifyProductDisplay(productName);
		Assert.assertTrue(chaeckMatch);
		
		cartPageObj.goToCheckout();
		
		checkOutPageObj = new CheckOutPage(driver);
		checkOutPageObj.selectCountry();
		checkOutPageObj.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_is_displayed_on_ConfirmationPage(String string) {
		
		confirmationPageObj = new ConfirmationPage(driver);
		String confirmMessage = confirmationPageObj.verifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
	}
	
	@Then("{string} message is displayed")
	public void error_message_is_displayed(String string) {
		Assert.assertEquals(string, landingPageObj.getErrorMessage());
	}
}
