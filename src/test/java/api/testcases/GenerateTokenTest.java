package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

//import api.endpoints.Routes;
import api.payloads.TokenPayload;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GenerateTokenTest {
	
	public static String token;
	
	@Test
	public void generateToken()
	{
		TokenPayload payload = new TokenPayload();
		
		payload.setClientEmail("mani" + System.currentTimeMillis() + "@gmail.com");
		payload.setClientName("Manikandan");
		
		
		Response response = RestAssured
		        .given()
		        .spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
		        .body(payload)
		        .when()
		        .post("/api-clients/");
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 201);
		
		token = response.jsonPath().getString("accessToken");
	}

}
