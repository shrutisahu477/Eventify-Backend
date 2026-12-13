
package com.eventbooking.dto;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;

class RegisterRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory()
                .getValidator();
    }

    @Test
    void shouldRejectEmptyFullName() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("");
        request.setEmail("test@gmail.com");
        request.setPassword("password123");

        Set<ConstraintViolation<RegisterRequest>> violations =
                validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    void shouldRejectInvalidEmail() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("Test User");
        request.setEmail("testgmail.com");
        request.setPassword("password123");

        Set<ConstraintViolation<RegisterRequest>> violations =
                validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    void shouldRejectShortPassword() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("Test User");
        request.setEmail("test@gmail.com");
        request.setPassword("12345");

        Set<ConstraintViolation<RegisterRequest>> violations =
                validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    void shouldAcceptValidRegistrationDetails() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("Test User");
        request.setEmail("test@gmail.com");
        request.setPassword("password123");

        Set<ConstraintViolation<RegisterRequest>> violations =
                validator.validate(request);

        assertTrue(violations.isEmpty());
    }
}
