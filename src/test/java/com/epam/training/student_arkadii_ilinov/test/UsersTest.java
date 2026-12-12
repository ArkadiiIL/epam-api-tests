package com.epam.training.student_arkadii_ilinov.test;

import com.epam.training.student_arkadii_ilinov.service.UsersService;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;

class UsersTest {
    private final UsersService usersService = new UsersService();

    @Test
    void getUsersShouldReturn200() {
        usersService.getUsers()
                .then()
                .assertThat()
                .statusCode(200);
    }

    @Test
    void getUsersShouldReturnJsonContentType() {
        String headerName = "Content-Type";
        String expectedContentType = "application/json; charset=utf-8";
        usersService.getUsers()
                .then()
                .assertThat()
                .header(headerName, notNullValue())
                .header(headerName, expectedContentType);
    }

    @Test
    void getUsersShouldReturnTenUsers() {
        usersService.getUsers()
                .then()
                .assertThat()
                .body("$", hasSize(10));
    }
}
