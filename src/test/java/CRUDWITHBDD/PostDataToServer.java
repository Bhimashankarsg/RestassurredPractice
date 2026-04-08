package CRUDWITHBDD;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static  io.restassured.RestAssured .*;

public class PostDataToServer {
     @Test
     public void postDataToServer() {
    	 
    JSONObject jsonobj = new JSONObject();
    jsonobj.put("createdBy", "manju");
    jsonobj.put("projectName", "Apollo21");
     jsonobj.put("status", "Created");	 
    jsonobj.put("teamSize",0);	
    
    System.out.println("added");
    
    
    
    
    
    
    
   Response resp = given()
    .contentType(ContentType.JSON)
    .body(jsonobj.toJSONString())
    .when()
    .post("http://49.249.28.218:8091/addProject");
   
   resp.prettyPrint();
   System.out.println( resp.prettyPrint());
   resp.prettyPeek();
   System.out.println(resp.prettyPeek());
   resp.asString();
   System.out.println( resp.asString());
   resp.then().log().all();
   //resp.then().time(Matchers.)
    	 
     }
     
}
