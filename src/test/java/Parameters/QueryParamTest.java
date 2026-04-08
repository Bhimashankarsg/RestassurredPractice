package Parameters;

import org.testng.annotations.Test;

import static  io.restassured.RestAssured.*;

public class QueryParamTest {
	
	@Test
	public void sampletest() {
	
		given()
		.queryParam("ProjectName", "Orange709")
		.when()
		.get("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}

}
