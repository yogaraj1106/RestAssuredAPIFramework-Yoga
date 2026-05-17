package api.utilities;

import api.endpoints.Routes;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationUtil {

    public static RequestSpecification getRequestSpecification() {

        return new io.restassured.builder.RequestSpecBuilder()

                .setBaseUri(Routes.BASE_URL)

                .addHeader("Content-Type", "application/json")

                .build();
    }
}