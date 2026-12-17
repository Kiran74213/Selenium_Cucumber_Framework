package kiran.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import kiran.pageObjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPageObj;
	public WebDriver intializeDriver() throws IOException {
		
		//properties class
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\kiran\\resources\\GlobalData.properties"); //fis(object) convert this file into input stream object
		prop.load(fis);
		
		// Use the browser system property if it exists; otherwise, use the browser value from the properties file.
		String browserName = System.getProperty("browser") != null 
			                ? System.getProperty("browser") 
			                : prop.getProperty("browser");
		
		// String browserName = prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.manage().window().maximize();
		
		return driver;
	}
	
	
	// Extrct data from json file
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		
		// read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
		// Strring to HashMap - Jackson Databid
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {	
		});
		return data;
	}
	
	//Take screenshot
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//reports//"+ testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//"+ testCaseName + ".png";
	}
	
	@BeforeMethod(alwaysRun=true) //alwaysRun=true -- if we do this it can run under any group
	public LandingPage launchApplication() throws IOException {
		
		driver = intializeDriver();
		landingPageObj = new LandingPage(driver);
		landingPageObj.gotoPage();
		
		return landingPageObj;
	}
	
	@AfterMethod(alwaysRun=true) //alwaysRun=true -- if we do this it can run under any group
	public void tearDown() {
		driver.close();
	}
}
