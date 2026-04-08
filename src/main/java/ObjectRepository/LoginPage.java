package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Generic_FileUtility.FileUtility;

public class LoginPage{

		WebDriver driver;
		
		public LoginPage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(id="username")
		private RemoteWebElement usernamefield;
		
		@FindBy(id="inputPassword")
		private WebElement passwordfield;
		
		@FindBy(xpath = "//button[text()='Sign in']")
		private WebElement loginBtn;
		
		
		public WebElement getUsername() {
			return usernamefield;
		}


		public WebElement getPassword() {
			return passwordfield;
		}


		public WebElement getLoginBtn() {
			return loginBtn;
		}


		public void loginToapp(String url, String username, String password) {
		//	waitForPageToLoad(driver);
			
			driver.manage().window().maximize();
			driver.get(url);
			usernamefield.sendKeys(username);
			passwordfield.sendKeys(password);
			loginBtn.click();
		}
		FileUtility flib = new FileUtility();
		public void loginToapp() throws Throwable {
		//	waitForPageToLoad(driver);
			driver.manage().window().maximize();
			driver.get(flib.getDataFromPropertiesFile("baseurl"));
			usernamefield.sendKeys(flib.getDataFromPropertiesFile("username"));
			passwordfield.sendKeys(flib.getDataFromPropertiesFile("password"));
			loginBtn.click();
		}
	}

