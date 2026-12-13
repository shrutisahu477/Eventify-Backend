
package com.eventbooking.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventbooking.dto.BookingRequest;
import com.eventbooking.dto.BookingResponse;
import com.eventbooking.entity.Booking;
import com.eventbooking.entity.Event;
import com.eventbooking.entity.User;
import com.eventbooking.enums.BookingStatus;
import com.eventbooking.repository.BookingRepository;
import com.eventbooking.repository.EventRepository;
import com.eventbooking.repository.UserRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public BookingService(
            BookingRepository bookingRepository,
            EventRepository eventRepository,
            UserRepository userRepository) {

        this.bookingRepository = bookingRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    // Book Tickets
    @Transactional
    public BookingResponse bookTickets(String email, BookingRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Event not found"));

        if (!event.getEventDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Cannot book tickets for a past event");
        }

        if (request.getTicketCount() == null ||
                request.getTicketCount() < 1) {
            throw new IllegalArgumentException(
                    "Ticket count must be at least 1");
        }

        if (request.getTicketCount() > event.getAvailableSeats()) {
            throw new IllegalArgumentException(
                    "Not enough seats available");
        }

        BigDecimal totalPrice = event.getTicketPrice()
                .multiply(BigDecimal.valueOf(request.getTicketCount()));

        event.setAvailableSeats(
                event.getAvailableSeats() - request.getTicketCount());

        eventRepository.save(event);

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setEvent(event);
        booking.setTicketCount(request.getTicketCount());
        booking.setTotalPrice(totalPrice);
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus(BookingStatus.CONFIRMED);

        return mapToResponse(bookingRepository.save(booking));
    }

    // View User Bookings
    public List<BookingResponse> getUserBookings(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        return bookingRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Cancel Booking
    @Transactional
    public BookingResponse cancelBooking(Long bookingId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        Booking booking = bookingRepository
                .findByIdAndUserId(bookingId, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking not found or access denied"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalArgumentException(
                    "Booking is already cancelled");
        }

        Event event = booking.getEvent();

        if (!event.getEventDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Cannot cancel booking after the event has started");
        }

        event.setAvailableSeats(
                event.getAvailableSeats() + booking.getTicketCount());

        eventRepository.save(event);

        booking.setStatus(BookingStatus.CANCELLED);

        return mapToResponse(bookingRepository.save(booking));
    }

    // Convert Booking Entity to BookingResponse DTO
    private BookingResponse mapToResponse(Booking booking) {

        return new BookingResponse(
                booking.getId(),
                booking.getEvent().getId(),
                booking.getEvent().getEventName(),
                booking.getTicketCount(),
                booking.getTotalPrice(),
                booking.getBookingTime(),
                booking.getStatus()
        );
    }
}
