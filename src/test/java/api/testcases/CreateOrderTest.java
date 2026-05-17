package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.base.BaseTest;

//import api.endpoints.Routes;
import api.payloads.OrderPayload;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CreateOrderTest extends BaseTest {
	
	Logger logger = LogManager.getLogger(CreateOrderTest.class);

    public static String orderId;

    @Test
    public void createOrder() {
    	
    	//auto trigger test
        // Generate Token First
        //GenerateTokenTest gt = new GenerateTokenTest();
        //gt.generateToken();

        // Create Payload
        OrderPayload payload = new OrderPayload();

        payload.setBookId(1);
        payload.setCustomerName("Manikandan");
        
        logger.info("Starting Create Order API Test");

        // Send Request
        Response response = RestAssured
                .given()
                .spec(api.utilities.RequestSpecificationUtil.getRequestSpecification())
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .when()
                .post("/orders");

        response.then().log().all();
        
        logger.info("Sending POST Request to Create Order");

        // Validation
        Assert.assertEquals(response.getStatusCode(), 201);

        // Capture Order ID
        orderId = response.jsonPath().getString("orderId");

        System.out.println("Created Order ID : " + orderId);
        
        logger.info("Generated Order ID : " + orderId);
        
        
    }
    
    
    
    
}