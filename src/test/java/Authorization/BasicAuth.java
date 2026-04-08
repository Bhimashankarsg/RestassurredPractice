package Authorization;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;

public class BasicAuth {
	
	@Test
	public void sampleTest() {
	
		given()
		  .auth().basic("rmgyantra", "rmgy@9999")
		    .log().all()
		   .when()
		    .post("http://49.249.28.218:8091/login")
		     .then()
		        .log().all();
		    
		
		
		
		
		
		
	}

}
