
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

import com.eventbooking.dto.BookingRequest;
import com.eventbooking.dto.BookingResponse;
import com.eventbooking.entity.Booking;
import com.eventbooking.entity.Event;
import com.eventbooking.entity.User;
import com.eventbooking.enums.BookingStatus;
import com.eventbooking.repository.BookingRepository;
import com.eventbooking.repository.EventRepository;
import com.eventbooking.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void shouldBookTicketsSuccessfully() {

        User user = new User();
        user.setId(1L);
        user.setEmail("test@gmail.com");

        Event event = new Event();
        event.setId(1L);
        event.setEventName("Music Concert");
        event.setEventDateTime(LocalDateTime.now().plusDays(10));
        event.setTicketPrice(new BigDecimal("500"));
        event.setAvailableSeats(100);

        BookingRequest request = new BookingRequest();
        request.setEventId(1L);
        request.setTicketCount(2);

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(eventRepository.findById(1L))
                .thenReturn(Optional.of(event));

        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(invocation -> {
                    Booking booking = invocation.getArgument(0);
                    booking.setId(1L);
                    return booking;
                });

        BookingResponse response = bookingService.bookTickets(
                "test@gmail.com", request);

        assertEquals(2, response.getTicketCount());
        assertEquals(new BigDecimal("1000"), response.getTotalPrice());
        assertEquals(98, event.getAvailableSeats());
        assertEquals(BookingStatus.CONFIRMED, response.getStatus());
    }

    @Test
    void shouldNotBookMoreTicketsThanAvailableSeats() {

        User user = new User();
        user.setId(1L);

        Event event = new Event();
        event.setId(1L);
        event.setEventDateTime(LocalDateTime.now().plusDays(10));
        event.setAvailableSeats(1);

        BookingRequest request = new BookingRequest();
        request.setEventId(1L);
        request.setTicketCount(2);

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(eventRepository.findById(1L))
                .thenReturn(Optional.of(event));

        assertThrows(IllegalArgumentException.class,
                () -> bookingService.bookTickets("test@gmail.com", request));

        verify(bookingRepository, never()).save(any(Booking.class));
    }
}
