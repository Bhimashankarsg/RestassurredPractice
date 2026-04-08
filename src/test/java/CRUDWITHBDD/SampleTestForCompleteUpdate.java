package CRUDWITHBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured .*;

import java.util.concurrent.TimeUnit;

public class SampleTestForCompleteUpdate {
	
	@Test
	public void putDataToServer() {
	JSONObject jsonobj = new JSONObject();
	jsonobj.put("createdBy", "manju1101");
	
	jsonobj.put("status", "Created");
	jsonobj.put("teamSize", "");
	jsonobj.put("projectName", "Apollo1");
		
		Response Res = given()
		  .contentType(ContentType.JSON)
		    .body(jsonobj.toJSONString())
		      .when()
		       .put("http://49.249.28.218:8091/project/NH_PROJ_1874");
	
		         Res.then()
		     
		         
		            .assertThat().statusCode(201)
		              .log().all();
		              
	}

}
