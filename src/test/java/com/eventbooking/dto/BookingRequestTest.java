
package com.eventbooking.dto;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class BookingRequestTest {

    private final ValidatorFactory factory =
            Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    @Test
    void shouldAcceptValidBookingRequest() {

        BookingRequest request = new BookingRequest();
        request.setEventId(1L);
        request.setTicketCount(2);

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectInvalidTicketCount() {

        BookingRequest request = new BookingRequest();
        request.setEventId(1L);
        request.setTicketCount(0);

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectMissingEventId() {

        BookingRequest request = new BookingRequest();
        request.setEventId(null);
        request.setTicketCount(2);

        assertFalse(validator.validate(request).isEmpty());
    }
}
