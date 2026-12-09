package com.vtiger.BaseClassUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import genericDatabaseutility.Databaseutility;
import genericfileutility.ExcelUtility;
import genericfileutility.FileUtility;
import genericwebdriverutility.UtilityClassObject;
import genericwebdriverutility.WebDriverUtility;
import genricobjectrepository.HomePage;
import genricobjectrepository.LoginPage;

public class BaseClass {
	public WebDriver driver = null;
	public Databaseutility dlib = new Databaseutility();
	public FileUtility flib = new FileUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public ExcelUtility elib = new ExcelUtility();
	
	@BeforeSuite
	public void configBS() throws ClassNotFoundException, SQLException 
	{
	   dlib.connectToDatabase();
	   System.out.println("----Connected to Database----");
	}
	
	@BeforeClass
	public void configBC() throws IOException
	{
		String browser = flib.getdataFromPropertyFile("./src/test/resources/cd.properties", "browser");
		String url = flib.getdataFromPropertyFile("./src/test/resources/cd.properties", "url");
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
		System.out.println("--launched and navigated to app--");
	}
	@BeforeMethod
	public void configBM() throws IOException
	{
		String username = flib.getdataFromPropertyFile("./src/test/resources/cd.properties","username");
		String password = flib.getdataFromPropertyFile("./src/test/resources/cd.properties","password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(driver, username, password);
		System.out.println("----logged in to application----");
	}
	@AfterMethod
	public void configAM()
	{
		HomePage hp = new HomePage(driver);
		hp.logout();
		System.out.println("--After Method-----");
	}
	@AfterClass
	public void configAC()
	{
		//driver.quit();
		System.out.println("----close the browser----");
	}
	@AfterSuite
	public void configAS() throws SQLException
	{
		dlib.closeDataBase();
		System.out.println("----Dissconnect from database----");
	}

}
