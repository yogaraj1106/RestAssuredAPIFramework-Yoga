package api.testcases;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StatusTest {

    @Test
    public void verifyAPIStatus() {

        Response response = RestAssured
                .given()
                .when()
                .get("https://simple-books-api.click/status");

        response.then().log().all();

        int statusCode = response.getStatusCode();

        System.out.println("Status Code : " + statusCode);

        Assert.assertEquals(statusCode, 200);
    }
}