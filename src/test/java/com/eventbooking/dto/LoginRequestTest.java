
package com.eventbooking.dto;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class LoginRequestTest {

    private final ValidatorFactory factory =
            Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    @Test
    void shouldAcceptValidLoginRequest() {

        LoginRequest request = new LoginRequest();
        request.setEmail("test@gmail.com");
        request.setPassword("password123");

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectInvalidEmail() {

        LoginRequest request = new LoginRequest();
        request.setEmail("invalid-email");
        request.setPassword("password123");

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectEmptyEmail() {

        LoginRequest request = new LoginRequest();
        request.setEmail("");
        request.setPassword("password123");

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectEmptyPassword() {

        LoginRequest request = new LoginRequest();
        request.setEmail("test@gmail.com");
        request.setPassword("");

        assertFalse(validator.validate(request).isEmpty());
    }
}
