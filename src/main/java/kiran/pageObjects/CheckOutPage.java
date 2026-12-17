package kiran.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	
	//We create the constructor becouse we pass the driver as an argument while creating object
	WebDriver driver;
	public CheckOutPage(WebDriver driver) {
		super(driver); // pass the driver argument to the parent class(AbstractComponent) becouse parent class have no knowledge about driver
		this.driver = driver;
		PageFactory.initElements(driver, this); //Initializing the driver becouse @FindBy don't have knowledge about driver 
	}
	
	
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountryEle;
	
	@FindBy(xpath="//button[contains(@class, 'ta-item')][2]")
	WebElement selectOptionEle;
	
	public void selectCountry() {
		selectCountryEle.sendKeys("india");
		waitForElementToAppear(By.cssSelector(".ta-results"));
		selectOptionEle.click();
	}
	
	@FindBy(css=".action__submit")
	WebElement submitEle;
	
	public void submitOrder() {
		submitEle.click();
		
	}
}

