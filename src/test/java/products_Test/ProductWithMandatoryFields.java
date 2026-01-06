package products_Test;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import ObjectRepo.HomePage;
import ObjectRepo.ProductPage;
import generic_Utility.ExcelFileUtility;
import generic_Utility.JavaUtility;
import generic_Utility.WebDriverUtility;

@Listeners(ListenersImp.ImplementationOfListeners.class)
public class ProductWithMandatoryFields extends BaseClass {

	@Test(groups = "Smoke")
	public void ProductWithMandatoryField() throws IOException {
		
		WebDriverUtility wdU = new WebDriverUtility();
		wdU.implicitWait(driver);
		
		ExcelFileUtility efU = new ExcelFileUtility();
		String Quantity = efU.readDataFromExcelFile("Product", 1, 0);
		String PricePerUnit = efU.readDataFromExcelFile("Product", 1, 2);
		String SelectCategory = efU.readDataFromExcelFile("Product", 1, 3);
		String SelectVendor = efU.readDataFromExcelFile("Product", 1, 4);
		
//		product
		Reporter.log("ProductWithMandatoryField test case starts",true);
		HomePage hp = new HomePage(driver);
		hp.getProducts().click();
		
		ProductPage pg = new ProductPage(driver);
		pg.getAddProduct().click();
		pg.getQuantity().sendKeys(Quantity);
		WebElement ProductName = pg.getProductName();
		JavaUtility.enterRandomString(ProductName, 7);		
		pg.getPricePerUnit().sendKeys(PricePerUnit);	
			
		WebElement productCategory = pg.getProductCategory();
		wdU.select(SelectCategory, productCategory);	
		
		WebElement vendorID = pg.getVendorId();
		wdU.select(SelectVendor, vendorID);
		
		pg.getSubmitProduct().submit();
		pg.getCloseButton().click();
		Reporter.log("ProductWithMandatoryField test case ends",true);
	}

}
