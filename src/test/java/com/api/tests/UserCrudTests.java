package com.api.tests;

import com.api.base.BaseTest;
import com.api.endpoints.Routes;
import com.api.pojo.UserRequest;
import com.api.pojo.UserResponse;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserCrudTests extends BaseTest {

    private static String createdUserId;

    @Test(priority = 1, description = "GET all users and validate JSON Schema & pagination")
    public void testGetUsersListWithSchemaValidation() {
        File schemaFile = new File(System.getProperty("user.dir") + "/src/main/resources/schemas/users-list-schema.json");

        given()
                .spec(requestSpec)
                .queryParam("page", 2)
        .when()
                .get(Routes.GET_USERS_LIST)
        .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data", not(empty()))
                .body("data.size()", greaterThan(0))
                .body(JsonSchemaValidator.matchesJsonSchema(schemaFile));
    }

    @Test(priority = 2, description = "GET single user details and validate fields")
    public void testGetSingleUser() {
        File schemaFile = new File(System.getProperty("user.dir") + "/src/main/resources/schemas/user-schema.json");

        given()
                .spec(requestSpec)
                .pathParam("id", 2)
        .when()
                .get(Routes.GET_SINGLE_USER)
        .then()
                .statusCode(200)
                .body("data.id", equalTo(2))
                .body("data.email", equalTo("janet.weaver@reqres.in"))
                .body("data.first_name", equalTo("Janet"))
                .body(JsonSchemaValidator.matchesJsonSchema(schemaFile));
    }

    @Test(priority = 3, description = "GET non-existent user - negative test verifying 404")
    public void testGetNonExistentUserReturns404() {
        given()
                .spec(requestSpec)
                .pathParam("id", 999)
        .when()
                .get(Routes.GET_SINGLE_USER)
        .then()
                .statusCode(404)
                .body(equalTo("{}"));
    }

    @Test(priority = 4, description = "POST create user with POJO serialization and deserialization")
    public void testCreateUserWithPOJO() {
        UserRequest userPayload = new UserRequest("Shreya SDET", "QA Lead");

        Response response = given()
                .spec(requestSpec)
                .body(userPayload)
        .when()
                .post(Routes.CREATE_USER)
        .then()
                .statusCode(201)
                .extract().response();

        UserResponse userResponse = response.as(UserResponse.class);

        Assert.assertEquals(userResponse.getName(), "Shreya SDET", "Name mismatch in response!");
        Assert.assertEquals(userResponse.getJob(), "QA Lead", "Job mismatch in response!");
        Assert.assertNotNull(userResponse.getId(), "Generated user ID is null!");
        Assert.assertNotNull(userResponse.getCreatedAt(), "CreatedAt timestamp is null!");

        createdUserId = userResponse.getId();
    }

    @Test(priority = 5, description = "PUT update existing user details")
    public void testUpdateUser() {
        UserRequest updatedPayload = new UserRequest("Shreya SDET", "Principal QA Automation Engineer");

        given()
                .spec(requestSpec)
                .pathParam("id", 2)
                .body(updatedPayload)
        .when()
                .put(Routes.UPDATE_USER)
        .then()
                .statusCode(200)
                .body("name", equalTo("Shreya SDET"))
                .body("job", equalTo("Principal QA Automation Engineer"))
                .body("updatedAt", notNullValue());
    }

    @Test(priority = 6, description = "DELETE user and verify 204 No Content status")
    public void testDeleteUser() {
        given()
                .spec(requestSpec)
                .pathParam("id", 2)
        .when()
                .delete(Routes.DELETE_USER)
        .then()
                .statusCode(204);
    }
}
