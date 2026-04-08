package CRUDwithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForUpdateServer {
	@Test
	public void put() {
		
		JSONObject obj = new JSONObject();
		obj.put("createdBy", "abcded");
		obj.put("projectName", "jiomart01900");
		obj.put("teamSize", 0);
		obj.put("status","Created" );
		
	   RequestSpecification req = RestAssured.given();
	   req.contentType(ContentType.JSON);
	   req.body(obj.toJSONString());
	   
	    Response res = req.put("http://49.249.28.218:8091/project/NH_PROJ_131");
	    res.then().log().all();
	    res.then().assertThat().statusCode(200);
	   
		
		
		
		
		
		
	}

}
