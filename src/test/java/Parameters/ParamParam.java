package Parameters;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;

public class ParamParam {
	
	@Test
	public void sampleTest() {
		
     given()
     .param("ProjectId","NH_PROJ_499" )
     .log().all()
     .when()
     .get("http://49.249.28.218:8091/project")
     .then()
     .log().all();
     
	}

}
