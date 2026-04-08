package Generic_WebDriverUtility;

import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	private static final WebElement WebElement = null;

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void waitForElementPresent(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void switchToTabOnURL(WebDriver driver, String partialURL) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();

		while (it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);

			String actUrl = driver.getCurrentUrl();
			if (actUrl.contains(partialURL)) {
				break;
			}
		}
	}

	public void switchToTabOnTitle(WebDriver driver, String partialTitle) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();

		while (it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);

			String actUrl = driver.getTitle();
			if (actUrl.contains(partialTitle)) {
				break;
			}

		}
	}

	public void switchtoFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public void switchtoFrame(WebDriver driver, String nameID) {
		driver.switchTo().frame(nameID);
	}

	public void switchtoFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}

	public void switchtoAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void switchtoAlertAndCancel(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	public void switchtoAlertAndText(WebDriver driver) {
		driver.switchTo().alert().getText();
	}

	public void switchtoAlertAndSendkey(WebDriver driver) {
		driver.switchTo().alert().sendKeys("");
	}

	public void selectByText(WebElement element, String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}

	public void selectByIndex(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	public void selectByvalue(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	public void selectByoption(WebElement element) {
		Select sel = new Select(element); 
		sel.getOptions();
	}

	public void selectbyFirst(WebElement element) {
		Select sel = new Select(element);
		sel.getFirstSelectedOption();
	}

	public void deselectByindex(WebElement element, int index) {
		Select sel = new Select(element);
		sel.deselectByIndex(index);
	}

	public void deselectByvalue(WebElement element, String value) {
		Select sel = new Select(element);
		sel.deselectByValue(value);
	}

	public void deselectByText(WebElement element, String text) {
		Select sel = new Select(element);
		sel.deselectByVisibleText(text);
	}

	public void deselectByAll(WebElement element) {
		Select sel = new Select(element);
		sel.deselectAll();
	}

	public void moveToElement(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}

	public void moveByOffset(WebDriver driver, int integer, int integer1) {
		Actions action = new Actions(driver);
		action.moveByOffset(integer, integer1).perform();
	}

	public void doubleClick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}

	public void Rightclick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.contextClick(element).perform();
	}

	public void dragAndDrop(WebDriver driver, WebElement element, WebElement element1) {
		Actions action = new Actions(driver);
		action.dragAndDrop(element, element1).perform();
	}

	public void clickAndHold(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.clickAndHold(element).perform();
	}

	public void click(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.click(element).perform();
	}

	public void release(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.release(element).perform();
	}

	public void sendkeys(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.sendKeys(element).perform();
	}

	public void sendkey(WebDriver driver) {
		Actions action = new Actions(driver);
		action.sendKeys().perform();
	}
	public void scrollByAmount(WebDriver driver,int x,int y) {
		Actions action = new Actions(driver);
		action.scrollByAmount(x, y).perform();
	}

	public void windowScrollTo(WebDriver driver, int x, int y) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(arguments[0],arguments[1];", x, y);
	}
	public void windowScrollBy(WebDriver driver, int x, int y) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(arguments[0],arguments[1];", x, y);
	}
	public void scrollIntoView(WebDriver driver, WebElement element ) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollToView(true);", element);
	}
	public void scrolToBottom(WebDriver driver, WebElement element ) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("0,document.body.scrollHeight",element);
	}
	
	

}
