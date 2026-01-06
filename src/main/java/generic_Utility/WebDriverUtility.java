package generic_Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	
	public void implicitWait(WebDriver driver) {		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
	}
	
	public void select(String text, WebElement element) {
		Select obj = new Select(element);
		obj.selectByVisibleText(text);
	}

}
