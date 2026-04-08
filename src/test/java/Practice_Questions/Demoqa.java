package Practice_Questions;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Demoqa {
	@Test
	public void sampleTest() {
	/*	String body= "{\r\n"
				+ "  \"books\": [\r\n"
				+ "    {\r\n"
				+ "      \"isbn\": \"Megha\",\r\n"
				+ "      \"title\": \"string\",\r\n"
				+ "      \"subTitle\": \"string\",\r\n"
				+ "      \"author\": \"string\",\r\n"
				+ "      \"publish_date\": \"2026-02-18T07:32:08.314Z\",\r\n"
				+ "      \"publisher\": \"string\",\r\n"
				+ "      \"pages\": 0,\r\n"
				+ "      \"description\": \"string\",\r\n"
				+ "      \"website\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";*/
				
		
	                Response resp=  RestAssured.given()
		            .contentType(ContentType.JSON)
		            .when()
		            .get("https://demoqa.com/BookStore/v1/Books");
		            resp.then().log().all();
		            resp.then().assertThat().time(Matchers.lessThan(2000l));
		            resp.then().assertThat().statusCode(200);
		            resp.then().header("Connection",Matchers.equalTo("keep-alive"));
		            resp.then().body("books.title[0]",Matchers.equalTo("Git Pocket Guide"));
		
	}

}
