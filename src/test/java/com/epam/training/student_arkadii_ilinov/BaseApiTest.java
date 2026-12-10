package com.epam.training.student_arkadii_ilinov;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public abstract class BaseApiTest {
    protected static final RequestSpecification REQUEST_SPEC = new RequestSpecBuilder()
            .setBaseUri("https://jsonplaceholder.typicode.com")
            .build();
}
