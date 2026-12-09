package com.vtiger.Organization;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import genericfileutility.FileUtility;
import genericwebdriverutility.UtilityClassObject;
import genricobjectrepository.HomePage;
import genricobjectrepository.LoginPage;

@Listeners(com.vtiger.ListenerUtility.ListenerImplimentation.class)
public class CreateOrganizationRAnalyzer {
	
	@Parameters("BROWSER")
	@Test(groups = {"ST","RT"}, retryAnalyzer=com.vtiger.ListenerUtility.RetryAnalyzerImplimentation.class)
	public void createOrganization(@Optional String browser) throws IOException {
		
		WebDriver driver = null;
		
		FileUtility flib = new FileUtility();
		if(browser == null || browser.isEmpty()) {
		browser = flib.getdataFromPropertyFile("./src/test/resources/cd.properties", "browser");
		}
		String url = flib.getdataFromPropertyFile("./src/test/resources/cd.properties","url");
		String username = flib.getdataFromPropertyFile("./src/test/resources/cd.properties","username");
		String password = flib.getdataFromPropertyFile("./src/test/resources/cd.properties","password");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		UtilityClassObject.setDriver(driver);
		UtilityClassObject.getDriver().get(url);
	
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(driver, username, password);
		
		HomePage hp = new HomePage(driver);
		boolean orgLinkVerify = hp.getOrgLink().isDisplayed();
		
		
		Assert.assertTrue(orgLinkVerify);
		Assert.assertEquals("Assert", "Assert");
		Assert.fail();
		/*Assert.assertEquals("Assert", "Assert1");

		if(orgLinkVerify) {
			System.out.println("Organization link is present");
		}else 
			System.out.println("Organization link is not present");
		System.out.println("Test Script");
		Assert.fail();
	}*/
	}
}
