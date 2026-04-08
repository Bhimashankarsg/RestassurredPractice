package Complex_Post_Request;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured .*;

public class PostReq_JSONFile {
	@Test
	public void postDataToServer() {
	File fileobj = new File("./Pojo.json");
	
	given()
	  .contentType(ContentType.JSON)
	    .body(fileobj)
	      .when()
	        .post("http://49.249.28.218:8091/addProject")
	          .then()
	            .assertThat().statusCode(201)
	              .log().all();
	
	}

}
