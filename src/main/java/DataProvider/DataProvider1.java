package DataProvider;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class DataProvider1 {
	
	@Test(dataProvider = "loginCred")
	public void login(String username, String password) {
		System.out.println("Username : "+ username + "---> " + "Password : "+ password);
		
	}
	
	@DataProvider
	public Object[][] loginCred(){
		
		Object[][] obj = new Object[2][2];
		obj[0][0] = "ankit";
		obj[0][1] = "bohra";
		obj[1][0] = "anil";
		obj[1][1] = "singh";
		
		return obj; 
	}

}
