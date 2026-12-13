
package com.eventbooking.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.eventbooking.dto.EventRequest;
import com.eventbooking.dto.EventResponse;
import com.eventbooking.entity.Event;
import com.eventbooking.repository.EventRepository;
import com.eventbooking.repository.BookingRepository;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private EventService eventService;

    @Test
    void shouldCreateEventSuccessfully() {

        EventRequest request = new EventRequest();
        request.setEventCode("EVT100");
        request.setEventName("Music Concert");
        request.setDescription("Live music show");
        request.setVenue("City Hall");
        request.setEventDateTime(LocalDateTime.now().plusDays(10));
        request.setTicketPrice(new BigDecimal("500"));
        request.setTotalSeats(100);

        when(eventRepository.existsByEventCode("EVT100"))
                .thenReturn(false);

        when(eventRepository.save(any(Event.class)))
                .thenAnswer(invocation -> {
                    Event event = invocation.getArgument(0);
                    event.setId(1L);
                    return event;
                });

        EventResponse response = eventService.createEvent(request);

        assertEquals("EVT100", response.getEventCode());
        assertEquals("Music Concert", response.getEventName());
        assertEquals(100, response.getTotalSeats());
        assertEquals(100, response.getAvailableSeats());
    }

    @Test
    void shouldNotCreateEventWithDuplicateEventCode() {

        EventRequest request = new EventRequest();
        request.setEventCode("EVT100");

        when(eventRepository.existsByEventCode("EVT100"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> eventService.createEvent(request));
    }

    @Test
    void shouldNotDeleteEventWithExistingBookings() {

        Event event = new Event();
        event.setId(1L);

        when(eventRepository.findById(1L))
                .thenReturn(Optional.of(event));

        when(bookingRepository.existsByEventId(1L))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> eventService.deleteEvent(1L));

        verify(eventRepository, never()).delete(any(Event.class));
    }
}
