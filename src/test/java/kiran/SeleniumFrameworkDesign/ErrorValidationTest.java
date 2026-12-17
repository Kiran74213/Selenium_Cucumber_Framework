package kiran.SeleniumFrameworkDesign;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import kiran.TestComponents.BaseTest;
import kiran.TestComponents.Retry;
import kiran.pageObjects.CartPage;
import kiran.pageObjects.ProductCatalouge;


public class ErrorValidationTest extends BaseTest {
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class) // When we have doubt that the test might fail then it will RERUN the test again (only those test will RERUN in which the annotation is present retryAnalyzer=Retry.class )
	public void loginErrorValidation() throws IOException
	{	
		//String productName = "ADIDAS ORIGINAL";
		
		//Email - rahul121@gmail.com	password - Rahuldey@1
		//Email - rohit121@gmail.com	password - Rohitdey@1
		// -------please compare StandAloneTest with  how it is migrated to end-to-end test----------

		landingPageObj.loadingApplication("rrahul121@gmail.com", "Rahuldey@1");
		String errMess = landingPageObj.getErrorMessage();
		//Assert.assertEquals("Incorrect email or password.", errMess);
		Assert.assertEquals("Incorrect email or password.", errMess); // or is missing
		
	}
	
	@Test
	public void productErrorValidation() {
		
		String productName = "ADIDAS ORIGINAL";
		
		landingPageObj.loadingApplication("rohit121@gmail.com", "Rohitdey@1");
		
		ProductCatalouge productCatalougeObj = new ProductCatalouge(driver);
		productCatalougeObj.addProductToCart(productName);
		productCatalougeObj.addToCart();
		
		CartPage cartPageObj = new CartPage(driver);
		Boolean chaeckMatch = cartPageObj.VerifyProductDisplay("ADIDAS DUPLICATE");
		Assert.assertFalse(chaeckMatch);
	}

}
