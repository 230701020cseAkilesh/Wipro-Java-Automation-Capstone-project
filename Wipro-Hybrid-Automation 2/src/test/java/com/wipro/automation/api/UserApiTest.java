package com.wipro.automation.api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UserApiTest {
    @BeforeClass
    public void setBaseUri() {
        RestAssured.baseURI = System.getProperty(
                "api.baseUrl", "https://jsonplaceholder.typicode.com");
    }

    @Test
    public void getUserByIdReturnsExpectedUser() {
        given()
                .pathParam("id", 1)
        .when()
                .get("/users/{id}")
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", notNullValue());
    }
}
