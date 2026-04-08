package CRUDWITHBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured .*;

public class GetTest {
	@Test
	public void getDataFRomServer() {
		
	given().
	        get("https://reqres.in/api/users?page=2&page=5")
	       // .getHeader()
	        .then()
	        .assertThat().statusCode(200)
	        .log().all();
	}

}
