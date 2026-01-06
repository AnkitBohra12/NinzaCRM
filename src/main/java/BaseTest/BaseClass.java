
package BaseTest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;
import generic_Utility.PropertyFileUtility;
import generic_Utility.WebDriverUtility;

public class BaseClass {
	
	public WebDriver driver;

	PropertyFileUtility pfU = new PropertyFileUtility();
	
//	@Parameters({"BROWSER"})
	@BeforeClass()
	public void launchTheBrowser() throws IOException {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
//		String BROWSER = pfU.readDataFromPropertiesFile("Browser");
		
//		getting value from CMD
		String Browser = System.getProperty("BrowserName");
		
		switch(Browser){
			case "Chrome": driver = new ChromeDriver(settings);
			break;
			
			case "Firefox": driver = new FirefoxDriver();
			break;
			
			case "Edge": driver = new EdgeDriver();
			break;
			
			default: Reporter.log("Invalid browser",true);
			break;
		}
		
		Reporter.log("Launching the Browser");
		driver.manage().window().maximize();
		WebDriverUtility wdU = new WebDriverUtility();
		wdU.implicitWait(driver);
	}
	
	@BeforeMethod(groups = {"Smoke","Regression"})
	public void login() throws IOException {
//	Login 
		driver.get(pfU.readDataFromPropertiesFile("URL"));
		LoginPage logp = new LoginPage(driver);
		logp.getUsername().sendKeys(pfU.readDataFromPropertiesFile("Username"));
		logp.getPassword().sendKeys(pfU.readDataFromPropertiesFile("Password"));
		logp.getLoginButton().submit();
	}
		
	@AfterMethod(groups = {"Smoke","Regression"})
	public void logout() {			
//			logout
			HomePage hp = new HomePage(driver);
			hp.getClickUserIcon().click();
			hp.getLogoutButton().click();
			driver.quit();
	}
}
