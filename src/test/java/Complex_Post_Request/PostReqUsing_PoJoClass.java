package Complex_Post_Request;

import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;

import PojoClass_Utility.ProjectPojo;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured .*;

import java.util.Random;

public class PostReqUsing_PoJoClass {
	
	@Test
	public void PostDataToServer() {
		
		Random random = new Random();
		  int ramNum = random.nextInt();
		
		ProjectPojo pobj = new ProjectPojo("ABBC"+ramNum,"Created","Deepak",0);
	    
		given()
		 .contentType(ContentType.JSON)
		  .body(pobj)
		    .when()
		       .post("http://49.249.28.218:8091/addProject")
		         .then()
		           .assertThat().statusCode(201)
		             .log().all();
	
		
		
		
		
	}

}
