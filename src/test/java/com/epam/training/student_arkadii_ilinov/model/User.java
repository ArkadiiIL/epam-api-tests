package com.epam.training.student_arkadii_ilinov.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record User(String name, String username, String email) {
}
