package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.Routes;
import io.restassured.response.Response;
import io.restassured.RestAssured;

public class GetBooksTest {
	
	@Test
	public void getAllBooks()
	{
		
		Response response = RestAssured
		        .given()
		        .spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
		        .when()
		        .get("/books");
		
		response.then().log().all();
		
		int statusCode = response.getStatusCode();
		
		System.out.println("Status code is: "+statusCode);
		
		Assert.assertEquals(statusCode, 200);
	}
	
	@Test
	public void getFictionBooks()
	{
		Response response = RestAssured
				.given()
				.queryParam("type","fiction")
				.when()
				.get(Routes.GET_ALL_BOOKS);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test
	public void getSingleBook() {

	    Response response = RestAssured
	            .given()
	            .pathParam("bookId", 1)
	            .when()
	            .get(Routes.GET_SINGLE_BOOK);

	    response.then().log().all();

	    Assert.assertEquals(response.getStatusCode(), 200);
	}

}
