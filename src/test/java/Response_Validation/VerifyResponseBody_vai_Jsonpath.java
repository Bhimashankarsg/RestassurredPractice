package Response_Validation;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class VerifyResponseBody_vai_Jsonpath {
	@Test
	public void sampleTest() {
		Response res = RestAssured.given()
		.get("http://49.249.28.218:8091/projects-paginated");
		    res.then()
		     .log().all();
		    
		    
		    res.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		    res.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
		    res.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_340"));
		    
		  int  data = res.jsonPath().get("numberOfElements");
		  System.out.println(data);
		  
		 boolean data1 = res.jsonPath().get("pageable.sort.unsorted");
	String	 data3 = res.jsonPath().get("content[0].projectId");
		
		 List<String> lst = res.jsonPath().get("content.projectId");
		 System.out.println(lst);
	}

}
