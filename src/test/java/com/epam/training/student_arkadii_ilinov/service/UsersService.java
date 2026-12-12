package com.epam.training.student_arkadii_ilinov.service;

import com.epam.training.student_arkadii_ilinov.model.User;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UsersService extends BaseService {
    private static final String USER_ID_PATH = "/{id}";
    private static final RequestSpecification USERS_SPEC = new RequestSpecBuilder()
            .addRequestSpecification(BASE_SPEC)
            .setBasePath("/users")
            .build();

    public Response createUser(User user) {
        return given()
                .spec(USERS_SPEC)
                .body(user)
                .when()
                .post();
    }

    public Response getUsers() {
        return given()
                .spec(USERS_SPEC)
                .when()
                .get();
    }

    public Response getUser(int id) {
        return given()
                .spec(USERS_SPEC)
                .when()
                .get(USER_ID_PATH, id);
    }

    public Response updateUser(int id, User user) {
        return given()
                .spec(USERS_SPEC)
                .body(user)
                .when()
                .put(USER_ID_PATH, id);
    }

    public Response deleteUser(int id) {
        return given()
                .spec(USERS_SPEC)
                .when()
                .delete(USER_ID_PATH, id);
    }
}
