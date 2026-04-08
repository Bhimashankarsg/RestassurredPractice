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
	import org.testng.annotations.Test;

	import com.mysql.jdbc.Driver;

	import io.restassured.http.ContentType;

	import static io.restassured.RestAssured.*;

	public class CreateProject3 {
		@Test
		public void sampleTest() throws SQLException, InterruptedException {
			Random random=new Random();
			int ranNum=random.nextInt(5000);
			String projectName="njkop_"+ranNum;
			String project_id="TP22_"+ranNum;
			System.out.println(projectName);
			System.out.println(projectName);
		
			//Driver mydri = new Driver();
			Driver mydriver=new Driver();
			DriverManager.registerDriver(mydriver);
			Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
			Statement stat=conn.createStatement();
			ResultSet se=stat.executeQuery("desc project;");
			while (se.next()) {
			    System.out.println(se.getString(1));
			}
			se.close();
	      String query = "INSERT INTO project (project_id,created_by,created_on,project_name,status,team_size) VALUES ('"+project_id+"','ss','07/10/2025','"
	    	        + projectName + "','Created', 0)";
	        stat.executeUpdate(query);
	        
			ResultSet se2 = stat.executeQuery("select * from project where project_name='" + projectName + "'");
			ResultSetMetaData a = se2.getMetaData();
			int count=a.getColumnCount();
			while (se2.next()) { 
			    for (int i = 1; i <= count; i++) {
			        System.out.print(se2.getString(i) + " | ");
			    }
			    System.out.println();
			}
			se2.close();
			String updatepro="{\r\n"
					+ "  \"createdBy\": \"ayesha_saba\",\r\n"
					+ "  \"projectName\": \"newPro\",\r\n"
					+ "  \"status\": \"Created\",\r\n"
					+ "  \"teamSize\": 0\r\n"
					+ "}";
			
			
			given()
			.pathParam("id", project_id)
			.contentType(ContentType.JSON)
			.body(updatepro)
			.when()
			.put("http://49.249.28.218:8091/project/{id}")
			.then().log().all();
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
			driver.findElement(By.xpath("//div[@class='col-sm-6']/select[@class=\"form-control\"]//option[@value='projectName']"));
			driver.findElement(By.xpath("//div[@class='col-sm-6']/input[@placeholder='Search by Project Id']")).sendKeys(projectName);
			Thread.sleep(3000);
			driver.findElement(By.xpath("//i[@title='Delete']")).click();
			Thread.sleep(3000);
			
			
			WebElement ele1=driver.findElement(By.xpath("//table[@class='table table-striped table-hover']//tr[1]/td[1]"));
			driver.findElement(By.xpath("//input[@value='Delete']")).click();
		}

	}	


