package CRUDWITHBDD;

import static io.restassured.RestAssured .*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class SampleTestForPartialUpdate {
    @Test
	public void patch() {
	
		
		JSONObject obj = new JSONObject();
		obj.put("createdBy", "Megha");
		
		
		given()
		.contentType(ContentType.JSON)
		   .body(obj.toJSONString())
		     .when()
		       .patch("http://49.249.28.218:8091/project/NH_PROJ_132")
		         .then()
		            .log().all();
		
		
		
		
	}
	
	
	
	
}
