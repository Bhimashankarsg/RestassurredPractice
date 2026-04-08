package Implementation;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;
	import java.util.HashMap;
	import java.util.Map;
	import java.util.Random;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.support.ui.Select;
	import org.testng.annotations.Test;
	import org.testng.Assert;

import com.mysql.jdbc.Driver;


	import static io.restassured.RestAssured.*;

	public class CreateProjectTest {
		@Test
		    public void sampleTest() throws InterruptedException, SQLException {
			Random random=new Random();
			int ranNum=random.nextInt();
			String projectName="mnopp_"+ranNum;
			
			final Map<String, Object> chromePrefs = new HashMap<>();
			chromePrefs.put("credentials_enable_service", false);
			chromePrefs.put("profile.password_manager_enabled", false);
		    chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one
			final ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.setExperimentalOption("prefs", chromePrefs);
			WebDriver driver=new ChromeDriver(chromeOptions);
			
			
			driver.manage().window().maximize();
			driver.get("http://49.249.28.218:8091/");
			driver.findElement(By.id("username")).sendKeys("rmgyantra");
			driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(3000);
			
			driver.findElement(By.linkText("Projects")).click();
			driver.findElement(By.xpath("//span[text()='Create Project']")).click();
			driver.findElement(By.xpath("//input[@name='projectName']")).sendKeys(projectName);
			driver.findElement(By.xpath("//input[@name='createdBy']")).sendKeys("qwert");
			Thread.sleep(3000);
			
			WebElement ele = driver.findElement(By.xpath("//div[@class='form-group']/label[text()='Project Status* ']/../select[@name='status']"));
			ele.click();
			
			
			
			Select s=new Select(ele);
			s.selectByValue("Created");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@value='Add Project']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[@class='col-sm-6']/select[@class=\"form-control\"]//option[@value='projectName']"));
			driver.findElement(By.xpath("//div[@class='col-sm-6']/input[@placeholder='Search by Project Id']")).sendKeys(projectName);
			Thread.sleep(3000);
			
			WebElement ele1=driver.findElement(By.xpath("//table[@class='table table-striped table-hover']//tr[1]/td[1]"));
			String projectId=ele1.getText();
			System.out.println(projectId);
		
			
			 //Backed Testing
			 given()
			.pathParam("id", projectId)
			.when()
			.get("http://49.249.28.218:8091/project/{id}")
			.then().log().all();
			 
			
			 //database validation 
			  Driver mydriver=new Driver();
			  DriverManager.registerDriver(mydriver);
			 Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
			 Statement stat=conn.createStatement();
			 
			 ResultSet se=stat.executeQuery("select * from project");
			
			 boolean flag=false;
			 
			while(se.next()) {
			if(se.getString(1).equals(projectId)) {
				// System.out.println(se.getString(1));
				System.out.println(se.getString(1));
				flag=true;
				break;
			 
				
			}
			}
			
			Assert.assertTrue(flag, "project is created in DB");
			
			
		}

	}


