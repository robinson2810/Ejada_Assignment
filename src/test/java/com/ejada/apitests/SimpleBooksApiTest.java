package com.ejada.apitests;

import com.ejada.api.ApiHelper;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SimpleBooksApiTest {

    private static int orderId;

    @BeforeClass
    public void setup() {
        // Register client and obtain token once for the whole test class
        ApiHelper.registerAndGetToken();
    }

    @Test(priority = 1, description = "GET /status - API should be OK")
    public void testApiStatus() {
        Response response = ApiHelper.baseRequest()
            .get("/status");

        response.then().statusCode(200);
        String status = response.jsonPath().getString("status");
        Assert.assertEquals(status, "OK", "API status is not OK");
    }

    @Test(priority = 2, description = "GET /books - list all books")
    public void testGetAllBooks() {
        Response response = ApiHelper.baseRequest()
            .get("/books");

        response.then().statusCode(200);
        int count = response.jsonPath().getList("$").size();
        Assert.assertTrue(count > 0, "Books list is empty");
    }

    @Test(priority = 3, description = "GET /books?type=fiction - filter by type")
    public void testGetFictionBooks() {
        Response response = ApiHelper.baseRequest()
            .queryParam("type", "fiction")
            .get("/books");

        response.then().statusCode(200);
        // All returned books must be fiction
        response.jsonPath().getList("type").forEach(type ->
            Assert.assertEquals(type, "fiction"));
    }

    @Test(priority = 4, description = "GET /books/:id - get single book")
    public void testGetSingleBook() {
        Response response = ApiHelper.baseRequest()
            .get("/books/1");

        response.then().statusCode(200);
        String name = response.jsonPath().getString("name");
        Assert.assertNotNull(name, "Book name should not be null");
    }

    @Test(priority = 5, description = "POST /orders - create a new order")
    public void testCreateOrder() {
        String body = """
            {
              "bookId": 23,
              "customerName": "Ejada Tester1"
            }
            """;

        Response response = ApiHelper.authRequest()
            .body(body)
            .post("/orders");

        response.then().statusCode(201);
        orderId = response.jsonPath().getInt("orderId");
        Assert.assertTrue(orderId > 0, "Order ID should be positive");
    }

    @Test(priority = 6, description = "GET /orders - get all orders",
          dependsOnMethods = "testCreateOrder")
    public void testGetOrders() {
        Response response = ApiHelper.authRequest()
            .get("/orders");

        response.then().statusCode(200);
        Assert.assertFalse(response.jsonPath().getList("$").isEmpty(),
            "Orders list should not be empty");
    }

    @Test(priority = 7, description = "PATCH /orders/:id - update customer name",
          dependsOnMethods = "testCreateOrder")
    public void testUpdateOrder() {
        String body = """
            { "customerName": "Updated Ejada" }
            """;

        Response response = ApiHelper.authRequest()
            .body(body)
            .patch("/orders/" + orderId);

        // PATCH returns 204 No Content on success
        response.then().statusCode(204);
    }

    @Test(priority = 8, description = "DELETE /orders/:id - delete the order",
          dependsOnMethods = {"testCreateOrder", "testUpdateOrder"})
    public void testDeleteOrder() {
        Response response = ApiHelper.authRequest()
            .delete("/orders/" + orderId);

        response.then().statusCode(204);
    }
}