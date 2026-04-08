package Implementation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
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
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

import PojoClass_Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateProject2 {
@Test
public void sampleTest() throws SQLException, InterruptedException {
	Random random=new Random();
	int ranNum=random.nextInt();
	String projectName="klmnop_"+ranNum;
	
	
	ProjectPojo pobj=new ProjectPojo(projectName,"Created","bvgyu",0);
		Response res=given()
	.contentType(ContentType.JSON)
	.body(pobj)
	.when()
	.post("http://49.249.28.218:8091/addProject");
	String projectId=res.jsonPath().get("projectId");
	System.out.println(projectId);
	res.then().log().all();
	
	//ProjectPojo pobjs = new ProjectPojo(projectName,"Created","joiup",0);
	
	
	Driver mydriver=new Driver();
	DriverManager.registerDriver(mydriver);
	Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
	Statement stat=conn.createStatement();
	//ResultSet se=stat.executeQuery("select * from project where project_id=projectId;");
	ResultSet se = stat.executeQuery("select * from project where project_id='" + projectId + "'");
	ResultSetMetaData a = se.getMetaData();
	
	 
	int count=a.getColumnCount();
	while (se.next()) { // ✅ move cursor to the first (or next) row
	    for (int i = 1; i <= count; i++) {
	        System.out.print(se.getString(i) + " | ");
	    }
	    System.out.println();
	}
	System.out.println("added susscessfully");
	
	
	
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
	Thread.sleep(3000);
	//driver.findElement(By.xpath("//div[@class='col-sm-6']/select[@class=\"form-control\"]//option[@value='projectName']"));
	WebElement ele2=driver.findElement(By.xpath("//div[@class='col-sm-6']/select[@class=\"form-control\"]"));
	ele2.click();
	//System.out.println("===Created===");
	
	Select s=new Select(ele2);
	s.selectByValue("projectName");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//div[@class='col-sm-6']/input[@placeholder='Search by Project Name']")).sendKeys(projectName);
	Thread.sleep(3000);
	WebElement ele1=driver.findElement(By.xpath("//table[@class='table table-striped table-hover']//tr[1]/td[1]"));
	
	String projectIdd=ele1.getText();
	System.out.println(projectIdd);
	Assert.assertEquals(projectId,projectIdd);
	
	
}
}
