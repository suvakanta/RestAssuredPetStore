package com.example.apitesting.utils;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup() {
        // Set the base URI for RestAssured
        RestAssured.baseURI = "https://petstore.swagger.io/v2/user";
    }
}