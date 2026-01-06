package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	
	public CreateCampaignPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "campaignName")
	private WebElement campaginName;
	
	@FindBy(name = "targetSize")
	private WebElement targetSize;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createCampaginButton;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closeButton;
	
	@FindBy(xpath = "//div[contains(text(),'Campaign')]")
	private WebElement toastMessage;
	
	@FindBy(name="expectedCloseDate")
	private WebElement ExpectedCloseDate;
	
	@FindBy(name="targetAudience")
	private WebElement TargetAudience;
	
	@FindBy(name="campaignStatus")
	private WebElement CampaginStatus;
	
	@FindBy(name="description")
	private WebElement Description;

	public WebElement getExpectedCloseDate() {
		return ExpectedCloseDate;
	}

	public WebElement getTargetAudience() {
		return TargetAudience;
	}

	public WebElement getCampaginStatus() {
		return CampaginStatus;
	}

	public WebElement getDescription() {
		return Description;
	}

	public WebElement getToastMessage() {
		return toastMessage;
	}

	public WebElement getCampaginName() {
		return campaginName;
	}

	public WebElement getTargetSize() {
		return targetSize;
	}

	public WebElement getCreateCampaginButton() {
		return createCampaginButton;
	}

	public WebElement getCloseButton() {
		return closeButton;
	}
}
