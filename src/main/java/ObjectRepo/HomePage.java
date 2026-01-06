package ObjectRepo;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaign;
	
	@FindBy(linkText = "Contacts")
	private WebElement contacts;

	@FindBy(linkText = "Products")
	private WebElement products;
	
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement clickUserIcon;
	
	@FindBy(xpath = "//div[@class='dropdown-item logout']")
	private WebElement logoutButton;
	
	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement campaignNameDD;
	
	@FindBy(xpath = "//input[@placeholder='Search by Campaign Name']")
	private WebElement searchByCampaignName;
	
	@FindBy(xpath = "//table[@class='table table-striped table-hover']")
	private List<WebElement> listOfCampaign;
	
	
	public WebElement getCampaignNameDD() {
		return campaignNameDD;
	}

	public WebElement getSearchByCampaignName() {
		return searchByCampaignName;
	}

	public WebElement getCampaign() {
		return campaign;
	}

	public WebElement getContacts() {
		return contacts;
	}

	public WebElement getProducts() {
		return products;
	}

	public WebElement getClickUserIcon() {
		return clickUserIcon;
	}

	public WebElement getLogoutButton() {
		return logoutButton;
	}
}
