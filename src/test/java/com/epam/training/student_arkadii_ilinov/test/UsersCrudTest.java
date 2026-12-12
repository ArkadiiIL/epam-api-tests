package com.epam.training.student_arkadii_ilinov.test;

import com.epam.training.student_arkadii_ilinov.model.User;
import com.epam.training.student_arkadii_ilinov.service.UsersService;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class UsersCrudTest {
    private static final int EXISTING_USER_ID = 1;

    private final UsersService usersService = new UsersService();
    private final User testUser = new User("Test User", "t_user", "test.user@example.com");

    @Test
    void createUserShouldReturnCreatedUser() {
        usersService.createUser(testUser)
                .then()
                .assertThat()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo(testUser.name()))
                .body("username", equalTo(testUser.username()))
                .body("email", equalTo(testUser.email()));
    }

    @Test
    void getUserShouldReturnUserById() {
        usersService.getUser(EXISTING_USER_ID)
                .then()
                .assertThat()
                .statusCode(200)
                .body("id", equalTo(EXISTING_USER_ID));
    }

    @Test
    void updateUserShouldReturnUpdatedUser() {
        usersService.updateUser(EXISTING_USER_ID, testUser)
                .then()
                .assertThat()
                .statusCode(200)
                .body("id", equalTo(EXISTING_USER_ID))
                .body("name", equalTo(testUser.name()))
                .body("username", equalTo(testUser.username()))
                .body("email", equalTo(testUser.email()));
    }

    @Test
    void deleteUserShouldReturn200() {
        usersService.deleteUser(EXISTING_USER_ID)
                .then()
                .assertThat()
                .statusCode(200);
    }
}