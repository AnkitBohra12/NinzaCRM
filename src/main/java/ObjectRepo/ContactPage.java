package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	
	public ContactPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "contactName")
	private WebElement contactName;
	
	@FindBy(name = "organizationName")
	private WebElement organizationName;
	
	@FindBy(name = "mobile")
	private WebElement mobile;
	
	@FindBy(name = "title")
	private WebElement title;
	
	@FindBy(xpath = "//div[@class='form-group']//div//button[@type='button']")
	private WebElement campaignButton;
}
