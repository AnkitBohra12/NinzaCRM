package campaign_Test;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import ObjectRepo.CampaignPage;
import ObjectRepo.CreateCampaignPage;
import generic_Utility.ExcelFileUtility;
import generic_Utility.JavaUtility;

@Listeners(ListenersImp.ImplementationOfListeners.class)
public class CampaignTest extends BaseClass {

	ExcelFileUtility efU = null;
	CampaignPage cp = null;
	CreateCampaignPage ccp = null;
	
	@Test(groups = "Smoke")
	public void CampaignWithMandatoryField() throws IOException, InterruptedException {		
		
		efU = new ExcelFileUtility();
		String TargetSize = efU.readDataFromExcelFile("Campaign", 1, 1);
			
//		create campagin
		cp = new CampaignPage(driver);
		cp.getCreateCampaign().click();	
		
		ccp = new CreateCampaignPage(driver);
		JavaUtility.enterRandomString(ccp.getCampaginName(), 8);
		
		ccp.getTargetSize().sendKeys(TargetSize);
		ccp.getCreateCampaginButton().submit();
		String toastMessage = ccp.getToastMessage().getText();
		System.out.println(toastMessage + " : this is toast message");
		ccp.getCloseButton().click();
		Assert.assertTrue(toastMessage.contains("Successfully Added"),"The Campagin is successfully created");
	}
	
	@Test(groups = "Regression")
	public void CampaignWithAllFields() throws EncryptedDocumentException, IOException {
		
		efU = new ExcelFileUtility();
		String TargetSize = efU.readDataFromExcelFile("Campaign", 1, 1);
		String TargetAudience = efU.readDataFromExcelFile("Campaign", 1, 3);
		String CampaginStatus = efU.readDataFromExcelFile("Campaign", 1, 4);
		String Description = efU.readDataFromExcelFile("Campaign", 1, 5);

//		create campaign
		cp = new CampaignPage(driver);
		cp.getCreateCampaign().click();	
		
//		expected closeDate
		ccp = new CreateCampaignPage(driver);
		ccp.getExpectedCloseDate().sendKeys(JavaUtility.getRequiredDate(20));
		
//		campaign name
		JavaUtility.enterRandomString(ccp.getCampaginName(), 10);
		
//		target audience
		ccp.getTargetAudience().sendKeys(TargetAudience);
		
//		campagin Status
		ccp.getCampaginStatus().sendKeys(CampaginStatus);
		
//		Description
		ccp.getDescription().sendKeys(Description);		
		
//		target size
		ccp.getTargetSize().sendKeys(TargetSize);		
		ccp.getCreateCampaginButton().submit();
		
		String toastMessage = ccp.getToastMessage().getText();
		System.out.println(toastMessage + " : this is toast message");
//		ccp.getCloseButton().click();
		Assert.assertTrue(toastMessage.contains("Successfully Added"),"The Campagin is successfully created");	
		
	}
	
}
