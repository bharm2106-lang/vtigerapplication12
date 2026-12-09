package genricobjectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	
	@FindBy(xpath = "//img[contains(@title,'Create Organization')]")
	private WebElement createOrgBtn;
	
	@FindBy(xpath ="//input[@name='accountname']")
	private WebElement orgNameTxt;
	
	public OrganizationPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getCreateOrgBtn() {
		return createOrgBtn;
	}
	
	public WebElement getOrgNameTxt() {
		return orgNameTxt;
	}

}