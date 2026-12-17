package kiran.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import kiran.TestComponents.BaseTest;
import kiran.pageObjects.CartPage;
import kiran.pageObjects.CheckOutPage;
import kiran.pageObjects.ConfirmationPage;
import kiran.pageObjects.OrderPage;
//import kiran.pageObjects.LandingPage;
import kiran.pageObjects.ProductCatalouge;

public class SubmitOrderTest extends BaseTest {
	
	String productName = "ADIDAS ORIGINAL";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitOrder(HashMap<String, String> mapData) throws IOException
//	public void submitOrder(String email, String password, String productName) throws IOException
	{	
		//Email - rahul121@gmail.com	password - Rahuldey@1
		// -------please compare StandAloneTest with  how it is migrated to end-to-end test----------

//		landingPageObj.loadingApplication("rahul121@gmail.com", "Rahuldey@1");
		landingPageObj.loadingApplication(mapData.get("email"), mapData.get("password"));
		
		ProductCatalouge productCatalougeObj = new ProductCatalouge(driver);
		
		productCatalougeObj.addProductToCart(mapData.get("product"));
		productCatalougeObj.addToCart();
		
		CartPage cartPageObj = new CartPage(driver);
		Boolean chaeckMatch = cartPageObj.VerifyProductDisplay(mapData.get("product"));
		Assert.assertTrue(chaeckMatch);
		
		
		cartPageObj.goToCheckout();
		
		CheckOutPage checkOutPageObj = new CheckOutPage(driver);
		checkOutPageObj.selectCountry();
		checkOutPageObj.submitOrder();
		
	
		ConfirmationPage confirmationPageObj = new ConfirmationPage(driver);
		String confirmMessage = confirmationPageObj.verifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	}
	
	@Test(dependsOnMethods={"submitOrder"})
	public void orderHistoryTest() {
		landingPageObj.loadingApplication("rahul121@gmail.com", "Rahuldey@1");
		OrderPage orderPageObj = landingPageObj.goToOrderPage();
		Assert.assertTrue(orderPageObj.VerifyProductDisplay(productName));
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		// Reads the JSON file and converts each JSON object into a HashMap.
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\kiran\\Data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
	}
	
	
//	@DataProvider
//	public Object[][] getData() {
//		
//		return new Object[][] {{"rahul121@gmail.com", "Rahuldey@1", "ADIDAS ORIGINAL"}, {"rohit121@gmail.com","Rohitdey@1","ZARA COAT 3"}};
//	}
	
	
//	@DataProvider
//	public Object[][] getData() {
//		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "rahul121@gmail.com");
//		map.put("password", "Rahuldey@1");
//		map.put("product", "ADIDAS ORIGINAL");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "rohit121@gmail.com");
//		map1.put("password", "Rohitdey@1");
//		map1.put("product", "ZARA COAT 3");
//		
//		return new Object[][] {{map}, {map1}};
//	}
	

	
}
