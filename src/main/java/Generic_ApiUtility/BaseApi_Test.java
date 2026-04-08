package Generic_ApiUtility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import Generic_DatabaseUtility.DataBaseUtility;
import Generic_FileUtility.FileUtility;
import Generic_WebDriverUtility.JavaUtility;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApi_Test {
 public static JavaUtility jLibs = new JavaUtility();
 public static FileUtility fLibs  = new FileUtility();
 public static  DataBaseUtility dbLib = new DataBaseUtility();
 public static RequestSpecification specreqobj;
 public static ResponseSpecification specresobj;
 
 
 
 @BeforeSuite
 
 public void configBS() throws Throwable {
	dbLib.getDbconnection(); 
	System.out.println("===connectToDB======");
	
	 RequestSpecBuilder builder = new RequestSpecBuilder();
	 builder.setContentType(ContentType.JSON);
	 builder.setBaseUri(fLibs.getDataFromPropertiesFile("BASEUri"));
	 specreqobj= builder.build();
	 
	 ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
	 resBuilder.expectContentType(ContentType.JSON);
	 specresobj= resBuilder.build();
	 
 }
 
 @AfterSuite
 public void configAS() throws Throwable {
	 dbLib.closeDbconnection();
	 System.out.println("==disconnectToDB=====");
 }

}
