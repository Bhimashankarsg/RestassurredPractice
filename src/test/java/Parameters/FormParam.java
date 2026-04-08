package Parameters;

import org.testng.annotations.Test;

import static  io.restassured.RestAssured.*;

public class FormParam {
	
	@Test
	public void sampleTest() {
		
		given()
		.formParam("ProjectId", "NH_PROJ_500")
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
		
		
	}

}
