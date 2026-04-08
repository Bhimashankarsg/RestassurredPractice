package SSL_Certificate;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SslCertificateTest {
	
	@Test
	public void sslcertificate() {
		
	JSONObject jobj = new JSONObject();
	jobj.put("city", "Bangalore");
	jobj.put("country", "India");
	jobj.put("email", "abcd21@gmail.com");
	jobj.put("firstName", "Megha");
	jobj.put("gender", "FEMALE");
	jobj.put("lastName", "h");
	
	
	jobj.put("password", "Megha@25");
	jobj.put("phone", "9535423012");
	jobj.put("state", "Karnataka");
	jobj.put("zoneId", "ALPHA");
	
	given()
	.relaxedHTTPSValidation()
	.contentType(ContentType.JSON)
	.body(jobj)
	.when()
	.post("https://www.shoppersstack.com/shopping")
	.then().log().all();
	
		
	}

}
