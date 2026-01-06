package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement addProduct;
	
	@FindBy(name = "quantity")
	private WebElement quantity;
	
	@FindBy(name = "productName")
	private WebElement productName;
	
	@FindBy(name = "price")
	private WebElement pricePerUnit;
	
	@FindBy(name = "productCategory")
	private WebElement productCategory;
	
	@FindBy(name = "vendorId")
	private WebElement vendorId;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement submitProduct;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closeButton;

	public WebElement getAddProduct() {
		return addProduct;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getPricePerUnit() {
		return pricePerUnit;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getVendorId() {
		return vendorId;
	}

	public WebElement getSubmitProduct() {
		return submitProduct;
	}

	public WebElement getCloseButton() {
		return closeButton;
	}

}
