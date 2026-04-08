package CRUDwithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestforCreateDataServer {
	@Test
	public void postDataToServer() {
		
	JSONObject jsonObj = new JSONObject();
	jsonObj.put("createdBy", "abcde");
	jsonObj.put("projectName", "jiomart019");
	jsonObj.put("status", "Created");
	jsonObj.put("teamSize",0);
	
	RequestSpecification req = RestAssured.given();
	req.contentType(ContentType.JSON);
	req.body(jsonObj.toJSONString());
		
		Response res = req.given().post("http://49.249.28.218:8091/addProject");
		res.then().log().all();
		res.then().assertThat().statusCode(201);
		
	
		
		
		
	}

}
