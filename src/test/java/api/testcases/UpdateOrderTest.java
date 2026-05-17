package api.testcases;

import org.testng.Assert;
import api.base.BaseTest;
import org.testng.annotations.Test;

import api.endpoints.Routes;
import api.payloads.UpdateOrderPayload;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UpdateOrderTest extends BaseTest {

    @Test
    public void updateOrder() {

        // Create Order First
        CreateOrderTest cot = new CreateOrderTest();
        cot.createOrder();

        // Create PATCH Payload
        UpdateOrderPayload payload = new UpdateOrderPayload();

        payload.setCustomerName("Updated Yoga");

        // Send PATCH Request
        Response response = RestAssured
                .given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .pathParam("orderId", CreateOrderTest.orderId)
                .body(payload)
                .when()
                .patch(Routes.UPDATE_ORDER);

        response.then().log().all();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 204);

        System.out.println("Order Updated Successfully");
    }
    
    @Test
    public void verifyUpdatedOrder() {

        // Create Order
        CreateOrderTest cot = new CreateOrderTest();
        cot.createOrder();

        // Update Payload
        UpdateOrderPayload payload = new UpdateOrderPayload();

        payload.setCustomerName("Updated Yoga");

        // PATCH Request
        RestAssured
        	.given()
        	.spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
        	.header("Authorization", "Bearer " + GenerateTokenTest.token)
        	.pathParam("orderId", CreateOrderTest.orderId)
        	.body(payload)
        	.when()
        	.patch("/orders/{orderId}");

        // GET Updated Order
        Response response = RestAssured
                .given()
                .spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + GenerateTokenTest.token)
                .pathParam("orderId", CreateOrderTest.orderId)
                .when()
                .get("/orders/{orderId}");

        response.then().log().all();

        // Validate Updated Name
        String updatedName = response.jsonPath().getString("customerName");

        Assert.assertEquals(updatedName, "Updated Yoga");

        System.out.println("Updated Customer Name : " + updatedName);
    }
}