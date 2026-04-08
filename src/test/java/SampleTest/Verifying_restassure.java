package SampleTest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Verifying_restassure {
	@Test
	public void SampleGetRequest() {
		Response res =RestAssured.given().header("x-api-key","reqres-free-v1").get("https://reqres.in/api/users?page");
		System.out.println(res.prettyPrint());
	}

}
