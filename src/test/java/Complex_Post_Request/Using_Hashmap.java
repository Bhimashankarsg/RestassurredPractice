package Complex_Post_Request;

import   java.util.HashMap;

import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;

import io.restassured.http.ContentType;

import  static io.restassured.RestAssured.*;

public class Using_Hashmap {
	
	
	@Test
	public void PostDataToServer() {
		
		
		HashMap<String , Object> map = new HashMap<String, Object>();
		map.put("createdBy", "rfgty");
		map.put("projectName", "mnoup");
		map.put("status", "Created");
		map.put("teamSize", 0);
	
		given()
		  .contentType(ContentType.JSON)
		   .body(map)
		     .when()
		       .post("http://49.249.28.218:8091/addProject")
		       .then()
		         .assertThat().statusCode(201)
		         .log().all();
		
		
	}

}
