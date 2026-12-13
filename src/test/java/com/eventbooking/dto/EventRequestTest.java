
package com.eventbooking.dto;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class EventRequestTest {

    private final ValidatorFactory factory =
            Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    @Test
    void shouldAcceptValidEventRequest() {

        EventRequest request = new EventRequest();

        request.setEventCode("EVT100");
        request.setEventName("Music Concert");
        request.setDescription("Live music show");
        request.setVenue("City Hall");
        request.setEventDateTime(LocalDateTime.now().plusDays(10));
        request.setTicketPrice(new BigDecimal("500"));
        request.setTotalSeats(100);

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectInvalidTicketPrice() {

        EventRequest request = new EventRequest();

        request.setEventCode("EVT100");
        request.setEventName("Music Concert");
        request.setVenue("City Hall");
        request.setEventDateTime(LocalDateTime.now().plusDays(10));
        request.setTicketPrice(new BigDecimal("0"));
        request.setTotalSeats(100);

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectInvalidTotalSeats() {

        EventRequest request = new EventRequest();

        request.setEventCode("EVT100");
        request.setEventName("Music Concert");
        request.setVenue("City Hall");
        request.setEventDateTime(LocalDateTime.now().plusDays(10));
        request.setTicketPrice(new BigDecimal("500"));
        request.setTotalSeats(0);

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectPastEventDate() {

        EventRequest request = new EventRequest();

        request.setEventCode("EVT100");
        request.setEventName("Music Concert");
        request.setVenue("City Hall");
        request.setEventDateTime(LocalDateTime.now().minusDays(1));
        request.setTicketPrice(new BigDecimal("500"));
        request.setTotalSeats(100);

        assertFalse(validator.validate(request).isEmpty());
    }
}
