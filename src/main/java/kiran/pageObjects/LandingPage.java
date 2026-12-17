package kiran.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;
	
	
	// Creating WebElement so that we send the keys
	public LandingPage(WebDriver driver) {
		
		super(driver); // pass the driver argument to the parent class(AbstractComponent) becouse parent class have no knowledge about driver
		// initialization the driver 
		this.driver = driver;
		
		PageFactory.initElements(driver, this); //Initializing the driver becouse @FindBy don't have knowledge about driver 
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//PageFactory
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='ng-trigger-flyInOut']")
	WebElement errorMessage;
	
	// SendKeys to fill the form
	public void loadingApplication(String email, String passw) {
		
		userEmail.sendKeys(email);
		password.sendKeys(passw);
		submit.click();
	}
	
	// Invalid user id or password error message
	public String getErrorMessage() {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	// Get the page
	public void gotoPage() {
		driver.get("https://rahulshettyacademy.com/client");
	}
}
