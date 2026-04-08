package CRUDWITHBDD;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;

public class SampleTestForDelete {
  @Test
  public void delete() {
	  
	  given()
	  .delete("http://49.249.28.218:8091/project/NH_PROJ_132")
	    .then()
	      .assertThat().statusCode(204)
	        .log().all();
	  
	  
  }
}
