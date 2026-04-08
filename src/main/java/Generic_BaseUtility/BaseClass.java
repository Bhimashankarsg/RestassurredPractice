package Generic_BaseUtility;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.comcast.cm.objectRepositoryUtility.HomePage;
import com.comcast.cm.objectRepositoryUtility.LoginPage;

import Generic_DatabaseUtility.DataBaseUtility;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_WebDriverUtility.JavaUtility;
import Generic_WebDriverUtility.UtilityClassObject;
import Generic_WebDriverUtility.WebDriverUtility;



public class BaseClass {

	public static DataBaseUtility dbLib = new DataBaseUtility();
	public static FileUtility fLib = new FileUtility();
	public static ExcelUtility eLib = new ExcelUtility();
	public static JavaUtility jLib = new JavaUtility();
	public static WebDriverUtility wLib = new WebDriverUtility();

	public WebDriver driver;
	public static WebDriver sdriver;

	@BeforeSuite(alwaysRun = true)
	public void configBS() throws SQLException {
		System.out.println("==Connect to DB, Report config==");
		dbLib.getDbconnection();
	}

	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional("firefox") String browser) throws Throwable {
		System.out.println(("==Launch the Browser=="));
//		String BROWSER= browser;
		String BROWSER = System.getProperty("browser",fLib.getDataFromPropertiesFile("browser"));

		if (BROWSER.equalsIgnoreCase("chrome")) {
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--disable-notifications");
			option.addArguments("--disable-save-password-bubble");
			option.addArguments("--start-maximized");
			Map<String,Object> prefs = new HashMap<String, Object>();
			prefs.put("credentials_enable_service" , false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection" , false);
			option.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(option); 
		}else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		sdriver = driver;
		UtilityClassObject.setDriver(driver);

	}

	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		String URL = System.getProperty("url",fLib.getDataFromPropertiesFile("url"));
		System.out.println("URL:" + URL);
		String USERNAME = System.getProperty("username",fLib.getDataFromPropertiesFile("username"));
		String PASSWORD = System.getProperty("password",fLib.getDataFromPropertiesFile("password"));
		LoginPage lp = new LoginPage(driver);
		//lp.loginToapp(URL, USERNAME, PASSWORD);

	}

	@AfterMethod(alwaysRun = true)
	public void configAM() {
		HomePage hp = new HomePage(driver);
		//hp.logout(driver);
		System.out.println("==logout==");

	}

	@AfterClass(alwaysRun = true)
	public void configAC() {
//		UtilityClassObject.getTest().info("==close the Browser==");
		if (driver != null) 
			driver.quit();
	}

	@AfterSuite(alwaysRun = true)
	public void configAS() throws SQLException {
//		UtilityClassObject.getTest().info("==close DB , Report backup ==");
		dbLib.closeDbconnection();
	}

}


