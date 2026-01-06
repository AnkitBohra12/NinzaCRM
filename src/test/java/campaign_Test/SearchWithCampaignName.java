package campaign_Test;

import java.util.List;

import org.openqa.selenium.WebElement;

import BaseTest.BaseClass;
import ObjectRepo.HomePage;
import generic_Utility.WebDriverUtility;

public class SearchWithCampaignName extends BaseClass {
	
	public void CampaignName() {
		
		HomePage hp = new HomePage(driver);
		WebDriverUtility wdU = new WebDriverUtility();
		wdU.select("from excel",hp.getCampaignNameDD());
		
//		hp.getCampaign().sendKeys("anything form excel");
//		List<WebElement> campaignNames = hp.getSearchByCampaignName();
//		for(String campaign : campaignNames) {
			
		}
		
		
	}

