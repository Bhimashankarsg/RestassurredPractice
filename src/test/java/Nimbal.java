import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Nimbal {
	
		int ran = new Random().nextInt(1,100);
		String inv_id = "gabbarsingh"+ran;
		public String token;
		Response resp;
		
		//create token
		@Test
		public void token() {
			
		String obj="{\r\n"
					+ "  \"access_key\": \"access_key_pKx7rWVgVpbXQvq2\",\r\n"
					+ "  \"access_secret\": \"access_secret_DX3w55VKAkXbx7aB\"\r\n"
					+ "}";
			
			resp=RestAssured.given()
			.contentType(ContentType.JSON)
			.body(obj).
			when()
			.post("https://api.nimbbl.tech/api/v3/generate-token");
			
			resp.then().log().all();
			token=resp.jsonPath().get("token").toString();
			System.out.println(token);
		}
		
			//create order
			@Test(dependsOnMethods = "token")
			public void create() {
			String obj2="{\r\n"
					+ "  \"quantity\": 2,\r\n"
					+ "  \"amount_before_tax\": 2100,\r\n"
					+ "  \"tax\": 105,\r\n"
					+ "  \"total_amount\": 2205,\r\n"
					+ "  \"user\": {\r\n"
					+ "    \"email\": \"wonderwoman@themyscira.gov\",\r\n"
					+ "    \"first_name\": \"Diana\",\r\n"
					+ "    \"last_name\": \"Prince\",\r\n"
					+ "    \"country_code\": \"+91\",\r\n"
					+ "    \"mobile_number\": \"9876543210\"\r\n"
					+ "  },\r\n"
					+ "  \"shipping_address\": {\r\n"
					+ "    \"address_1\": \"1080 Beach Mansion\",\r\n"
					+ "    \"street\": \"Magic Beach Drive\",\r\n"
					+ "    \"landmark\": \"Opposite Magic Mountain\",\r\n"
					+ "    \"area\": \"Elyria\",\r\n"
					+ "    \"city\": \"Atlantis\",\r\n"
					+ "    \"state\": \"Castalia\",\r\n"
					+ "    \"pincode\": \"100389\",\r\n"
					+ "    \"address_type\": \"Beach House\",\r\n"
					+ "    \"label\": \"Sunny Home\"\r\n"
					+ "  },\r\n"
					+ "  \"billing_address\": {\r\n"
					+ "    \"address_1\": \"1080 Beach Mansion\",\r\n"
					+ "    \"street\": \"Magic Beach Drive\",\r\n"
					+ "    \"landmark\": \"Opposite Magic Mountain\",\r\n"
					+ "    \"area\": \"Elyria\",\r\n"
					+ "    \"city\": \"Atlantis\",\r\n"
					+ "    \"state\": \"Castalia\",\r\n"
					+ "    \"pincode\": \"100389\",\r\n"
					+ "    \"address_type\": \"Beach House\",\r\n"
					+ "    \"label\": \"Sunny Home\"\r\n"
					+ "  },\r\n"
					+ "  \"currency\": \"INR\",\r\n"
					+ "  \"invoice_id\": \""+inv_id+"\",\r\n"
					+ "  \"referrer_platform\": \"string\",\r\n"
					+ "  \"referrer_platform_version\": \"string\",\r\n"
					+ "  \"ip_address\": \"106.201.232.161\",\r\n"
					+ "  \"merchant_shopfront_domain\": \"https://merchant-shopfront.example.com\",\r\n"
					+ "  \"offer_enabled\": false,\r\n"
					+ "  \"validate_order_line_item\": false,\r\n"
					+ "  \"order_line_items\": [\r\n"
					+ "    {\r\n"
					+ "      \"sku_id\": \"item_2783027490\",\r\n"
					+ "      \"title\": \"Best Sliced Alphonso Mango\",\r\n"
					+ "      \"description\": \"The Alphonso mango is a seasonal fruit harvested from mid-April through the end of June. The time from flowering to harvest is about 90 days, while the time from harvest to ripening is about 15 days.The fruits generally weigh between 150 and 300 grams (5.3 and 10.6 oz), have a rich, creamy, tender texture and delicate, non-fibrous, juicy pulp. As the fruit matures, the skin of an Alphonso mango turns golden-yellow with a tinge of red across the top of the fruit\",\r\n"
					+ "      \"image_url\": \"https://en.wikipedia.org/wiki/Alphonso_mango#/media/File:Alphonso_mango.jpg\",\r\n"
					+ "      \"rate\": 1050,\r\n"
					+ "      \"quantity\": \"2\",\r\n"
					+ "      \"amount_before_tax\": \"2100.00\",\r\n"
					+ "      \"tax\": \"105.00\",\r\n"
					+ "      \"total_amount\": \"2205.00\",\r\n"
					+ "      \"serial_numbers\": [\r\n"
					+ "        \"359043372654548\",\r\n"
					+ "        \"359043371395481\"\r\n"
					+ "      ]\r\n"
					+ "    }\r\n"
					+ "  ],\r\n"
					+ "  \"bank_account\": {\r\n"
					+ "    \"account_number\": \"10038849992883\",\r\n"
					+ "    \"name\": \"Diana Prince\",\r\n"
					+ "    \"ifsc\": \"ICIC0000011\"\r\n"
					+ "  },\r\n"
					+ "  \"custom_attributes\": {\r\n"
					+ "    \"name\": \"Diana\",\r\n"
					+ "    \"place\": \"Themyscira\",\r\n"
					+ "    \"animal\": \"Jumpa\",\r\n"
					+ "    \"thing\": \"Tiara\"\r\n"
					+ "  }\r\n"
					+ "}";
			
			Response resp2=RestAssured
			.given()
			.contentType(ContentType.JSON)
			.auth().oauth2(token)
			.body(obj2)
			.when()
			.post("https://api.nimbbl.tech/api/v3/create-order");
			resp2.then().statusCode(201).log().all();

		}
			//get order
			@Test(dependsOnMethods = "create")
			public void get() {
				
			RestAssured.given()
			.contentType(ContentType.JSON)
			.auth().oauth2(token)
			.when()
			.get("https://api.nimbbl.tech/api/v3/order?order_id=o_rjyrr4A07ko9lJ84&invoice_id=" + inv_id)
			.then()
			.log().all();
			
		}

			
	}


