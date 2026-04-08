package RequestChaining;

import java.util.Random;

import org.testng.annotations.Test;

import PojoClass_Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import  static  io.restassured.RestAssured.*;

public class Scenario1_Delete_Project {
	  @Test
	  public void postDataToServer() {
		  
		  Random random = new Random();
		   int ranNum = random.nextInt();
		  
		  ProjectPojo pobj = new ProjectPojo("ABCD"+ranNum,"Created","xyzz",0);
		  
		  
		  Response resp = given()
				  .contentType(ContentType.JSON)
				  .body(pobj)
				 
		   .when()
		   
		    .post("http://49.249.28.218:8091/addProject");
		  resp.then()
		  .assertThat().statusCode(201)
		  .log().all();
		  
		  //capture project name from the respone 
		  String  projectId = resp.jsonPath().get("projectId");
		  System.out.println(projectId);
		    
		  //API-2 Delete project
		  given()
		  .delete("http://49.249.28.218:8091/project/"+projectId)
		   .then()
		   .log().all();
		  
		
	  }

}
