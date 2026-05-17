package api.testcases;

import org.testng.Assert;
import api.base.BaseTest;
import org.testng.annotations.Test;

import api.endpoints.Routes;
import api.utilities.RequestSpecificationUtil;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteOrderTest extends BaseTest {

    @Test
    public void deleteOrder() {

        // Create Order First
        CreateOrderTest cot = new CreateOrderTest();
        cot.createOrder();

        // Send DELETE Request
        Response response = RestAssured
                .given()
                .spec(RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + token)
                .pathParam("orderId", CreateOrderTest.orderId)
                .when()
                .delete("/orders/{orderId}");

        // Print Response
        response.then().log().all();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 204);

        System.out.println("Order Deleted Successfully");
    }

    @Test
    public void verifyDeletedOrder() {

        // Create Order First
        CreateOrderTest cot = new CreateOrderTest();
        cot.createOrder();

        // DELETE Order
        RestAssured
                .given()
                .spec(RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + GenerateTokenTest.token)
                .pathParam("orderId", CreateOrderTest.orderId)
                .when()
                .delete("/orders/{orderId}");

        // Try Fetching Deleted Order
        Response response = RestAssured
                .given()
                .spec(RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + GenerateTokenTest.token)
                .pathParam("orderId", CreateOrderTest.orderId)
                .when()
                .get("/orders/{orderId}");

        // Print Response
        response.then().log().all();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 404);

        System.out.println("Verified Order Is Deleted");
    }
}