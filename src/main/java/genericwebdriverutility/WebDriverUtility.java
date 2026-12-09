package genericwebdriverutility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void waitForPageLoad(WebDriver driver , int sec) {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(sec));
	}
	
	public WebDriverWait webDriverWaitObj(WebDriver driver , int sec) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(sec));
		return wait;
	}
	
	public void waitEleToBeVisible(WebDriver driver , int sec,WebElement element) {
		webDriverWaitObj(driver,sec).until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitUntilEleToBeClickable(WebDriver driver, int sec, WebElement element) {
		webDriverWaitObj(driver,sec).until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void waitUntilTogetTitle(WebDriver driver,int sec ,String title) {
		webDriverWaitObj(driver,sec).until(ExpectedConditions.titleContains(title));
	}
	
	public void waitUntilAlertToBePresent(WebDriver driver, int sec) {
		webDriverWaitObj(driver,sec).until(ExpectedConditions.alertIsPresent());
	}
	
	public Select dropdownObject(WebElement element) {
		Select sel = new Select(element);
		return sel;
	}
	
	public void handleDropdown(WebElement element, String text) {
		dropdownObject(element).selectByVisibleText(text);
	}
	
	public void handleDropdown1(WebElement element, String text) {
		dropdownObject(element).selectByIndex(0);
	}
	
	public void handleDropdown(String value,WebElement element) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	
	public void mousehover(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.click(element).perform();
		act.moveToElement(element).perform();
	}
	
	public Actions performActions(WebDriver driver) {
		Actions act = new Actions(driver);
		return act;
	}
	
	public void dragAndDrop(WebDriver driver, WebElement src, WebElement dst) {
		performActions(driver).dragAndDrop(src,dst);
	}
	
	public void dragAndDrop(WebDriver driver, WebElement element,int x, int y) {
		performActions(driver).dragAndDropBy(element,x,y);
	}
	
	public void doubleClick(WebDriver driver) {
		performActions(driver).doubleClick().perform();
	}
	
	public void doubleClick(WebDriver driver,WebElement element) {
		performActions(driver).doubleClick(element).perform();
	}
	
	public void rightClick(WebDriver driver) {
		performActions(driver).contextClick().perform();
	}
	
	public void rightClick(WebDriver driver , WebElement element) {
		performActions(driver).contextClick(element).perform();
	}
	
	public void enterKeyPress(WebDriver driver) {
		performActions(driver).sendKeys(Keys.ENTER).perform();
	}
	
	public void switchToWindow(WebDriver driver ,String expWind) {
		Set<String> window = driver.getWindowHandles();
		Iterator<String>it = window.iterator();
		while(it.hasNext())
		{
			String win = it.next();
			String currentTitle =driver.switchTo().window(win).getTitle();
			
			if(currentTitle.contains(expWind)) {
				break;
			}
		}
	}
	
	public Robot robotObj() throws AWTException {
		Robot rb = new Robot();
		return rb;
	}
	
	public void enterKey() throws AWTException {
		robotObj().keyPress(KeyEvent.VK_ENTER);
	}
	
	public void enterRelease() throws AWTException {
		robotObj().keyRelease(KeyEvent.VK_ENTER);
	}
	
	public void switchTOFrame(WebDriver driver , int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchTOFrame(WebDriver driver , String nameID) {
		driver.switchTo().frame(nameID);
	}
	
	public void switchTOFrame(WebDriver driver ,WebElement address) {
		driver.switchTo().frame(address);
	}
	
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	//this method will perform random scroll
	public void scrollBarAction(WebDriver driver) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,800)","");
	}
	
	//this method will scroll until specified element is found
	public void scrollAction(WebDriver driver, WebElement element) {
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		int y = element.getLocation().getY();
		jse.executeScript("window.scrollBy(0,"+y+")",element);
	}
	
	//scroll down till the bottom of page
	public void scrollDownTillBottomOfThePage(WebDriver driver) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	
	//scroll till element to be visible
	public void clickToBeVisible(WebDriver driver,WebElement element) {
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView()",element);
	}
	
	public void clickOnElement(WebDriver driver,WebElement element) {
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].click()",element);
	}
	
	public void jseUsingSendKeys(WebDriver driver,WebElement element,String expDate) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()",element);
	}
	
	public void scrollupTillElemntToBeVisible(WebDriver driver,WebElement element) {
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Point loc = element.getLocation();
		int x = loc.getX();
		int y = loc.getY();
		jse.executeScript("window.scrollBy("+x+","+y+")");
	}
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
