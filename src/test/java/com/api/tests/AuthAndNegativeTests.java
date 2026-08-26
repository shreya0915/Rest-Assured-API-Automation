package com.api.tests;

import com.api.base.BaseTest;
import com.api.endpoints.Routes;
import com.api.pojo.AuthRequest;
import com.api.pojo.AuthResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class AuthAndNegativeTests extends BaseTest {

    @Test(priority = 1, description = "POST successful user registration returning authentication token")
    public void testRegisterSuccessful() {
        AuthRequest authPayload = new AuthRequest("eve.holt@reqres.in", "pistol");

        Response response = given()
                .spec(requestSpec)
                .body(authPayload)
        .when()
                .post(Routes.REGISTER_USER)
        .then()
                .statusCode(200)
                .extract().response();

        AuthResponse authResponse = response.as(AuthResponse.class);
        Assert.assertNotNull(authResponse.getToken(), "Auth token should not be null!");
        Assert.assertEquals(authResponse.getId(), Integer.valueOf(4), "User ID mismatch in auth response!");
    }

    @Test(priority = 2, description = "POST registration failure when password is missing - 400 Bad Request")
    public void testRegisterUnsuccessfulMissingPassword() {
        AuthRequest authPayload = new AuthRequest("sydney@fife", null);

        given()
                .spec(requestSpec)
                .body(authPayload)
        .when()
                .post(Routes.REGISTER_USER)
        .then()
                .statusCode(400)
                .body("error", equalTo("Missing password"));
    }

    @Test(priority = 3, description = "POST successful login returning bearer token")
    public void testLoginSuccessful() {
        AuthRequest loginPayload = new AuthRequest("eve.holt@reqres.in", "cityslicka");

        given()
                .spec(requestSpec)
                .body(loginPayload)
        .when()
                .post(Routes.LOGIN_USER)
        .then()
                .statusCode(200)
                .body("token", equalTo("QpwL5tke4Pnpja7X4"));
    }

    @Test(priority = 4, description = "POST login failure when password is missing - 400 Bad Request")
    public void testLoginUnsuccessfulMissingPassword() {
        AuthRequest loginPayload = new AuthRequest("peter@klaven", null);

        given()
                .spec(requestSpec)
                .body(loginPayload)
        .when()
                .post(Routes.LOGIN_USER)
        .then()
                .statusCode(400)
                .body("error", equalTo("Missing password"));
    }
}
