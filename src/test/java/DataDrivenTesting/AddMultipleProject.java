package DataDrivenTesting;

import static  io.restassured.RestAssured.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class AddMultipleProject {
	@Test(dataProvider = "getData")
	public void sampleTest() {
		
//	String reqBody=	{
//			
//				  "createdBy": "xyzz",
//				  "projectName": "abcd",
//				  "status": "Completed",
//				  "teamSize": 0
//		}
//		
		given()
		.contentType(ContentType.JSON)
	//	.body(reqBody)
		.when()
		.post()
		.then()
		.log().all();
		
		
		
	}
	
//	@DataProvider
	//public Object[][]  getdata(){
		
		
		
		
//		Object[][] objarr=new Object[3][2] {
//			objarr[0][0]=" ";	;
//			objarr[0][1]=" ";
//			
			
			
		}
//	}
		
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	


