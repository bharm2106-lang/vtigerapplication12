package testNg;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderPractice {
	
	@DataProvider
	public Object[][] getData(){
		
		Object[][] obj= new Object[][] {
			{"bhaktii","420"},
			{"pooja","111"},
			{"bd","123"}
		};
		
		return obj;
	}
	
	@Test(dataProvider="getData" , groups ="RT")
	public void testData(String usn , String pwd) {
		System.out.println(usn);
		System.out.println(pwd);
	}

}
