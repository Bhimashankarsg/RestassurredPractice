package RequestChaining;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;

import PojoClass_Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import  static io.restassured.RestAssured.*;

public class Scenario2_addEmployee_Toproject {
	
	@Test
	public void sampletest() {
		
		Random ran = new Random();
		  int ranNum = ran.nextInt();
		  
		  //Add project inside the server
		  ProjectPojo pojo= new ProjectPojo("Mnop"+ranNum,"Created","iuop",0);
		 Response res = given()
		   .contentType(ContentType.JSON)
		   .body(pojo)
		   .when()
		   .post("http://49.249.28.218:8091/addProject");
		 res.then()
        .assertThat().statusCode(201)
        .and()
        .assertThat().body("msg", Matchers.equalTo("sucessfully added "))
        .log().all();
        
		//capture project name from the respone 
		  String  projectName = res.jsonPath().get("projectName");
		  System.out.println(projectName);
		  
		  
				
		
		
		
		
	}

}
