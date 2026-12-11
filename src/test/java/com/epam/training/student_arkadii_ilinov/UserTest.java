package com.epam.training.student_arkadii_ilinov;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;

class UserTest extends BaseApiTest {
    private static final String USERS_PATH = "/users";

    @Test
    void getUsersShouldReturn200() {
        given()
                .spec(REQUEST_SPEC)
                .when()
                .get(USERS_PATH)
                .then()
                .assertThat()
                .statusCode(200);
    }

    @Test
    void getUsersShouldReturnJsonContentType() {
        String headerName = "Content-Type";
        String expectedContentType = "application/json; charset=utf-8";
        given()
                .spec(REQUEST_SPEC)
                .when()
                .get(USERS_PATH)
                .then()
                .assertThat()
                .header(headerName, notNullValue())
                .header(headerName, expectedContentType);
    }

    @Test
    void getUsersShouldReturnTenUsers() {
        given()
                .spec(REQUEST_SPEC)
                .when()
                .get(USERS_PATH)
                .then()
                .assertThat()
                .body("$", hasSize(10));
    }
}
