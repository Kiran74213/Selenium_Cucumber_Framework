package kiran.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import kiran.AbstractComponent.AbstractComponent;

public class ProductCatalouge extends AbstractComponent {

	WebDriver driver;
	
	public ProductCatalouge(WebDriver driver) {//please read the comment provided at the end. 
		super(driver); // pass the driver argument to the parent class(AbstractComponent) becouse parent class have no knowledge about driver
		// If we extends the AbstractComponent class then we have to use the super() and inside the AbstractComponent class there 
		// is present a AbstractComponent constructer and for that we use the driver inside the super.
		// If we remove the AbstractComponent constructer then no need to add driver in super().
		this.driver = driver;
		PageFactory.initElements(driver, this); //Initializing the driver becouse @FindBy don't have knowledge about driver 
	}
	
	@FindBy(xpath = "//div/div[@class='col-lg-4 col-md-6 col-sm-10 offset-md-0 offset-sm-1 mb-3 ng-star-inserted']")
	List<WebElement> products;
	
	@FindBy(css=".ng-animiting")
	WebElement disAppearEle;
	
	
	// Creating a byLocator so that we can pass it in this waitForElementToAppear method
	By visibleProduct = By.cssSelector(".mb-3");
	By visibleTostMessage = By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(visibleProduct);
		return products;
	}
	
	public  WebElement getProductName(String productName) {
		
		WebElement prod =getProductList().stream().filter(product-> 
		product.findElement(By.xpath(".//b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) {
		
		WebElement addProd = getProductName(productName);
		addProd.findElement(By.xpath(".//button[contains(text(), 'Add To Cart')]")).click();
		waitForElementToAppear(By.cssSelector("#toast-container"));
		waitForElementToDisappear(disAppearEle);
	}
	/*
							CartPage cp = new CartPage(driver);
								             ↓
								      Constructor runs
								      
								             ↓
							PageFactory.initElements(driver, this)
							
								             ↓
								@FindBy elements initialized
								
								             ↓
									  cp.clickCheckout()
								             ↓
									  checkoutBtn.click() 

	-----------------------------------------------------------------------------------------------
		**If you initialize in the constructor**
		
		public CartPage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
		}
		
		***Then all your @FindBy elements are initialized when the CartPage object is created.**
		**So you can write methods like this**
		
		public void clickCheckout() {
    		checkoutBtn.click();
		}
		public void removeProduct() {
    		removeBtn.click();
		}
		-----------------------------------------------------------------------------------
		**If you DON'T initialize in the constructor**
		**You would need to initialize PageFactory somewhere before using those @FindBy elements.**
		
		public void clickCheckout() {
		    PageFactory.initElements(driver, this);
		    checkoutBtn.click();
		}

		public void removeProduct() {
		    PageFactory.initElements(driver, this);
		    removeBtn.click();
		}
		
		**That's repetitive and unnecessary**
		**So the constructor gives you a one-time initialization point:**
	*/
	
}
