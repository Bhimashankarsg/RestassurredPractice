import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONObject;

import static io.restassured.RestAssured.*;

public class Airpoortgap {

	@Test
	public void favoritesGet() {
		
		
		String body="{\r\n"
				+ "\"email\": \"test@airportgap.com\",\r\n"
				+ "\"password\": \"airportgappassword\"\r\n"
				+ "}";
		
		//favoritesPoJo body=new favoritesPoJo("test@airportgap.com", "airportgappassword");
		
		
		
		  HashMap<String, String> body1=new HashMap<String, String>(); 
		  body1.put("email","test@airportgap.com"); 
		  body1.put("password", "airportgappassword");
		 
		
	Response res =given()
					.contentType(ContentType.JSON)
					.body(body1)
					.when()
					.post("https://airportgap.com/api/tokens");
				res	.then()
					.log().all();
				
			String tokenData=	res.jsonPath().get("token");
			System.out.println(tokenData);
			
			
			Response favID=	given()
					.header("Authorization", "Bearer " + tokenData)
					.when()
					.get("https://airportgap.com/api/favorites");
				favID.then()
					.assertThat().statusCode(200)
					.log().all();
					
				   String favData=favID.jsonPath().get("data[1].id");
					System.err.println(favData);
			
					
					
					//patch
					/*
					 * String Partialbody= "{\n" +
					 * "  \"note\": \"My usual layover when visiting family, although it's really far away...\"\n"
					 * + "}";
					 */
					JSONObject Partialbody=new JSONObject();
					Partialbody.put("note", "My usual layover when visiting family, although it's really far away...");
					
					  String body2="{\r\n" +
					  "  \"note\": \"My usual layover when visiting family, although it's really far away...\"\r\n"
					  + "}";
					 
					
					given()
			        .contentType(ContentType.JSON)
			        .header("Authorization", "Bearer " + tokenData)
			        .body(body2)
			        .when()
			        
			        .patch("https://airportgap.com/api/favorites/"+favData)
			        .then()
			        .assertThat().statusCode(200)
			        .log().all();
					
					
					
	}

	
	}
	

