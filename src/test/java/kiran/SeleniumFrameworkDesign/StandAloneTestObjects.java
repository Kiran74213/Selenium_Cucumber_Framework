package kiran.SeleniumFrameworkDesign;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import kiran.TestComponents.BaseTest;
import kiran.pageObjects.CartPage;
import kiran.pageObjects.CheckOutPage;
import kiran.pageObjects.ConfirmationPage;
import kiran.pageObjects.LandingPage;
import kiran.pageObjects.ProductCatalouge;

public class StandAloneTestObjects extends BaseTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ADIDAS ORIGINAL";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.manage().window().maximize();
		
		//Email - rahul121@gmail.com	password - Rahuldey@1
		
		// -------please compare StandAloneTest with  how it is migrated to end-to-end test----------
		
		LandingPage landingPageObj = new LandingPage(driver);
		landingPageObj.gotoPage();
		landingPageObj.loadingApplication("rahul121@gmail.com", "Rahuldey@1");
		
		ProductCatalouge productCatalougeObj = new ProductCatalouge(driver);
		productCatalougeObj.addProductToCart(productName);
		productCatalougeObj.addToCart();
		
		CartPage cartPageObj = new CartPage(driver);
		Boolean chaeckMatch = cartPageObj.VerifyProductDisplay(productName);
		Assert.assertTrue(chaeckMatch);
		
		
		cartPageObj.goToCheckout();
		
		CheckOutPage checkOutPageObj = new CheckOutPage(driver);
		checkOutPageObj.selectCountry();
		checkOutPageObj.submitOrder();
		
	
		ConfirmationPage confirmationPageObj = new ConfirmationPage(driver);
		String confirmMessage = confirmationPageObj.verifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
//		driver.close();
		
		
		
	}

}
