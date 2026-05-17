package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

//import api.endpoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import api.base.BaseTest;

public class GetSingleOrderTest extends BaseTest {

    @Test
    public void getSingleOrder() {

        // Create Order First
        CreateOrderTest cot = new CreateOrderTest();
        cot.createOrder();

        // Send GET Request
        Response response = RestAssured
                .given()
                .spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + token)
                .pathParam("orderId", CreateOrderTest.orderId)
                .when()
                .get("/orders/{orderId}");

        response.then().log().all();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Validate Customer Name
        String customerName = response.jsonPath().getString("customerName");

        Assert.assertEquals(customerName, "Manikandan");

        System.out.println("Customer Name : " + customerName);
    }
}