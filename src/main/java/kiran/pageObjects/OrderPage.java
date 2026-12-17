package kiran.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class OrderPage extends AbstractComponent {
	
	//We create the constructor becouse we pass the driver as an argument while creating object
	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver); // pass the driver argument to the parent class(AbstractComponent) becouse parent class have no knowledge about driver
		this.driver = driver;
		PageFactory.initElements(driver, this); //Initializing the driver becouse @FindBy don't have knowledge about driver 
	}
	
	@FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> productNameList;

	public Boolean VerifyProductDisplay(String productName) {
		Boolean match = productNameList.stream().anyMatch(listItem -> listItem.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	
	
}
