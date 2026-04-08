package Response_Validation;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.util.List;

import io.restassured.response.Response;

public class ComplexJsonXPath {
	
	@Test
	public void sampleTest() {
		
         Response resp = given()
    .get("http://49.249.28.218:8091/projects-paginated");
          resp.then()
          .log().all();
          
        List<String> list = JsonPath.read(resp.asString(), ".content[*].projectName");
          for(String data:list) {
        	 System.out.println(data); 
          }
      
          List<String> list1=  JsonPath.read(resp.asString(), ".content[*].[?(@.projectName=='Airtel_141')].projectId");
		String actProjectId = list1.get(0);
		Assert.assertEquals(actProjectId, "NH_PROJ_356");
		
	}

}
