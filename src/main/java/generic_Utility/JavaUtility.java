package generic_Utility;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.WebElement;

public class JavaUtility {
	
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final SecureRandom RANDOM = new SecureRandom();
	
	public static String generateRandomString(int length) {
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			int index = RANDOM.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(index));
		}
		return sb.toString();
	}
	
	public static void enterRandomString(WebElement element, int length) {
		String randomText = generateRandomString(length);
		element.clear();
		element.sendKeys(randomText);
	}
	
	public static String getRequiredDate(int days) {
//		If we pass the days it will calculate the Date and return it
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String requiredDate = sim.format(cal.getTime());
		
		return requiredDate;
	}
	
	public static int generateNineDigitNumber() {
//		to generate random number
		Random random = new Random();
		int randomNum = random.nextInt(100000000,999999999);  // RT --> Int // 1st and last 9 digit number		
		return randomNum;
	}
	
	public static String getCurrentDateAndTime() {
//		to generate current date
		Date d = new Date();
		String date = d.toString().replace(" ", "_").replace(":", "_");
		return date;
	}

}
