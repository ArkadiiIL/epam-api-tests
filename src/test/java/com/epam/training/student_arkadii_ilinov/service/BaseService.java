package com.epam.training.student_arkadii_ilinov.service;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public abstract class BaseService {
    protected static final RequestSpecification BASE_SPEC = new RequestSpecBuilder()
            .setBaseUri("https://jsonplaceholder.typicode.com")
            .build();
}
