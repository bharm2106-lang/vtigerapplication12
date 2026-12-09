package genricobjectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Identification and Storing
	@FindBy(name = "user_name")
	private WebElement usernameEdit;
	
	@FindBy(name = "user_password")
	private WebElement passwordEdit;
	
	@FindBy(id = "submitButton")
	private WebElement submitBtn;
	
	//Lazy initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	//utilization
	public WebElement getUsernameEdit() {
		return usernameEdit;
	}
	public WebElement getPasswordEdit() {
		return passwordEdit;
	}
	public WebElement getLoginBtn() {
		return submitBtn;
	}
	
	//Bussiness Login
	public void loginToApp(WebDriver driver, String USERNAME , String PASSWORD) {
		usernameEdit.sendKeys(USERNAME);
		passwordEdit.sendKeys(PASSWORD);
		submitBtn.click();
	}
	
}
