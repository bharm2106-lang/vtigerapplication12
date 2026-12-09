package genericwebdriverutility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		//generate the random number
		Random random = new Random();
		int randomInt = random.nextInt(1000000);
		return randomInt;
	}
	
	public String getSystemDateInFormatDDMMYYY1() {
		Date date = new Date();
		SimpleDateFormat simp = new SimpleDateFormat("dd-mm-yyyy");
		String actDate = simp.format(date);
		return actDate;
	}
	
	public String getSystemDateInFormatDDMMYYY() {
		Date date = new Date();
		SimpleDateFormat simp = new SimpleDateFormat("yyyy-mm-dd");
		String actDate = simp.format(date);
		return actDate;
	}

}
