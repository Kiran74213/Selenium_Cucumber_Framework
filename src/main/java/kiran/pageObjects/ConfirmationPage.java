package kiran.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {
	
	//We create the constructor becouse we pass the driver as an argument while creating object
	WebDriver driver;
	public ConfirmationPage(WebDriver driver) {
		super(driver); // becouse we extends the abstract class but parenet class no idea about the driver so pass specific values(driver) to the parent.
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".hero-primary")
	WebElement confirmationMessageEle;
	
	public String verifyConfirmationMessage() {
		return confirmationMessageEle.getText();
	}
}
