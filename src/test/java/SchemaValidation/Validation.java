package SchemaValidation;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;




import PojoClass_Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;

public class Validation {
  @Test
  
  public void sampleTest() {
	  ProjectPojo pobj = new ProjectPojo("mnopq","created","cvopssssss", 0);
	  
	  Response resp = given()
			  .contentType(ContentType.JSON)
			  .body(pobj)
			  .when()
			  .post("http://49.249.28.218:8091/addProject");
	  resp.then().log().all();
	  resp.then().body(JsonSchemaValidator.matchesJsonSchema(new File("C:\\Users\\Win10\\eclipse-workspace\\BackendTestingProject\\src\\test\\resources\\SchemaValidations.json")));
		resp.then().body("msg",Matchers.instanceOf(String.class));	  
	  
	  resp.then().assertThat().time(Matchers.lessThan(900l));
	  
	  
  }
}
