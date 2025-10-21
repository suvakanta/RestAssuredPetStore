package com.example.apitesting.tests;

import com.example.apitesting.utils.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTest extends BaseTest {
    private final String userName = "testUser";

    @Test(priority = 1)
    public void createUser() {
        String requestBody = "{ \"id\": 0, \"username\": \"" + userName + "\", \"firstName\": \"Test\", \"lastName\": \"User\", \"email\": \"test@example.com\", \"password\": \"password\", \"phone\": \"1234567890\", \"userStatus\": 1 }";

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(200);
    }

    @Test(priority = 2)
    public void readUser() {
        String response = RestAssured.given()
                .pathParam("username", userName)
                .when()
                .get("/{username}")
                .then()
                .statusCode(200)
                .extract()
                .asString();

        Assert.assertTrue(response.contains(userName), "User should be found in the response");
    }

    @Test(priority = 3)
    public void updateUser() {
        String requestBody = "{ \"id\": 0, \"username\": \"" + userName + "\", \"firstName\": \"Updated\", \"lastName\": \"User\", \"email\": \"updated@example.com\", \"password\": \"newpassword\", \"phone\": \"0987654321\", \"userStatus\": 1 }";

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/" + userName)
                .then()
                .statusCode(200);
    }

    @Test(priority = 4)
    public void deleteUser() {
        RestAssured.given()
                .pathParam("username", userName)
                .when()
                .delete("/{username}")
                .then()
                .statusCode(200);
    }
}