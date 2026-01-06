package contact_Test;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import ObjectRepo.HomePage;

public class ContactWithMandatoryFields extends BaseClass {
	
	@Test
	public void createContactWithMandatoryFields() {
		HomePage hp = new HomePage(driver);
		hp.getContacts().click();
		
		
		
	}
}
