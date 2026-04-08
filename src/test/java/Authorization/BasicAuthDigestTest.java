package Authorization;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class BasicAuthDigestTest {
	
	@Test
	public void sampletest() {
		
		given()
		  .auth().digest("rmgyantra", "rmgy@9999")
		    .log().all()
		   .when()
		    .post("http://49.249.28.218:8091/login")
		     .then()
		        .log().all();
		
		
	}

}
