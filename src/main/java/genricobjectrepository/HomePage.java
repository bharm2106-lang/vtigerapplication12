package genricobjectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//a[text()='Organizations']")
	private WebElement orgLink;
	
	@FindBy(xpath ="//a[text()='Contacts']")
	private WebElement contactLink;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public WebElement getOrgLink() {
		return orgLink;
	}
	
	public WebElement getContactLink() {
		return contactLink;
	}
	
	public void logout() {
		
	}

}
