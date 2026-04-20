package com.ejada.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ApiHelper {

    private static final String BASE_URL = "https://simple-books-api.click";
    private static String accessToken;

    public static RequestSpecification baseRequest() {
        return given()
            .baseUri(BASE_URL)
            .header("Content-Type", "application/json")
            .log().all();
    }

    public static String registerAndGetToken() {
        String body = """
            {
              "clientName": "EjadaTest",
              "clientEmail": "ejada_test_%d@example.com"
            }
            """.formatted(System.currentTimeMillis());

        Response response = baseRequest()
            .body(body)
            .post("/api-clients/");

        response.then().statusCode(201);
        accessToken = response.jsonPath().getString("accessToken");
        return accessToken;
    }

    public static String getToken() {
        if (accessToken == null) {
            registerAndGetToken();
        }
        return accessToken;
    }

    public static RequestSpecification authRequest() {
        return baseRequest()
            .header("Authorization", "Bearer " + getToken());
    }
}