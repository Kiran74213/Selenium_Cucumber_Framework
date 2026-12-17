package kiran.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	//We create the constructor becouse we pass the driver as an argument while creating object
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver); // pass the driver argument to the parent class(AbstractComponent) becouse parent class have no knowledge about driver
		this.driver = driver;
		PageFactory.initElements(driver, this); //Initializing the driver becouse @FindBy don't have knowledge about driver 
	}
	
	@FindBy(css = ".cartSection h3")
	private List<WebElement> cartList;

	public Boolean VerifyProductDisplay(String productName) {
		Boolean match = cartList.stream().anyMatch(cartItem -> cartItem.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkOutEle;
	
	public void goToCheckout() {
		checkOutEle.click();
	}
	
	
}
