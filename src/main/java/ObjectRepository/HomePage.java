package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Generic_WebDriverUtility.WebDriverUtility;

public class HomePage {
	

		WebDriver driver;
		public HomePage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//div[@title='Logout']/*[local-name()='svg' and @role='img']")
		private WebElement logoutButton;
		
		@FindBy(linkText = "Projects")
		private WebElement projectLink;
		
		public WebElement getLogoutButton() {
			return logoutButton;
		}
		
		public WebElement getProjectLink() {
			return projectLink;
		}
		
		public void logout(WebDriver driver) {
			WebDriverUtility wlib = new WebDriverUtility();
			//wlib.waitForElementToBeVisible(driver, logoutButton);
			wlib.waitForElementPresent(driver, logoutButton);
		}
		
		
	}


