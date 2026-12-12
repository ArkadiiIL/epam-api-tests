package com.epam.training.student_arkadii_ilinov.service;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UsersService extends BaseService {
    private static final RequestSpecification USERS_SPEC = new RequestSpecBuilder()
            .addRequestSpecification(BASE_SPEC)
            .setBasePath("/users")
            .build();

    public Response getUsers() {
        return given()
                .spec(USERS_SPEC)
                .when()
                .get();
    }
}
