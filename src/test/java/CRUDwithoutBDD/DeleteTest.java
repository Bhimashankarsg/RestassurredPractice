package CRUDwithoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteTest {
	
	@Test
	public void getDeleteFromServer() {
		
	Response res = RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_131");
	res.then().assertThat().statusCode(204);
	res.then().log().all();
		 
	}

}
