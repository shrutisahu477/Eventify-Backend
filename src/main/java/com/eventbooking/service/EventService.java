
package com.eventbooking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventbooking.dto.EventRequest;
import com.eventbooking.dto.EventResponse;
import com.eventbooking.entity.Event;
import com.eventbooking.repository.EventRepository;
import com.eventbooking.repository.BookingRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    public EventService(
            EventRepository eventRepository,
            BookingRepository bookingRepository) {

        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

    // Create a new event
    public EventResponse createEvent(EventRequest request) {

        if (eventRepository.existsByEventCode(request.getEventCode())) {
            throw new IllegalArgumentException("Event code already exists");
        }

        if (!request.getEventDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Event date must be in the future");
        }

        Event event = new Event();

        event.setEventCode(request.getEventCode());
        event.setEventName(request.getEventName());
        event.setDescription(request.getDescription());
        event.setVenue(request.getVenue());
        event.setEventDateTime(request.getEventDateTime());
        event.setTicketPrice(request.getTicketPrice());
        event.setTotalSeats(request.getTotalSeats());
        event.setAvailableSeats(request.getTotalSeats());

        Event savedEvent = eventRepository.save(event);

        return mapToResponse(savedEvent);
    }

    // Get all events
    public List<EventResponse> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get event by ID
    public EventResponse getEventById(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        return mapToResponse(event);
    }

    // Search events by name
    public List<EventResponse> searchEvents(String name) {

        return eventRepository.findByEventNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update an event
    @Transactional
    public EventResponse updateEvent(Long id, EventRequest request) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        if (!event.getEventCode().equals(request.getEventCode())
                && eventRepository.existsByEventCode(request.getEventCode())) {
            throw new IllegalArgumentException("Event code already exists");
        }

        if (!request.getEventDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Event date must be in the future");
        }

        int bookedSeats = event.getTotalSeats() - event.getAvailableSeats();

        if (request.getTotalSeats() < bookedSeats) {
            throw new IllegalArgumentException(
                    "Total seats cannot be less than already booked seats");
        }

        event.setEventCode(request.getEventCode());
        event.setEventName(request.getEventName());
        event.setDescription(request.getDescription());
        event.setVenue(request.getVenue());
        event.setEventDateTime(request.getEventDateTime());
        event.setTicketPrice(request.getTicketPrice());
        event.setTotalSeats(request.getTotalSeats());
        event.setAvailableSeats(request.getTotalSeats() - bookedSeats);

        Event updatedEvent = eventRepository.save(event);

        return mapToResponse(updatedEvent);
    }

    // Delete an event
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        if (bookingRepository.existsByEventId(id)) {
            throw new IllegalArgumentException(
                    "Cannot delete this event because bookings already exist");
        }

        eventRepository.delete(event);
    }

    // Add seats to an event
    @Transactional
    public EventResponse addSeats(Long id, Integer seats) {

        if (seats == null || seats < 1) {
            throw new IllegalArgumentException("Seats must be at least 1");
        }

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        event.setTotalSeats(event.getTotalSeats() + seats);
        event.setAvailableSeats(event.getAvailableSeats() + seats);

        Event updatedEvent = eventRepository.save(event);

        return mapToResponse(updatedEvent);
    }

    // Convert Event entity into EventResponse DTO
    private EventResponse mapToResponse(Event event) {

        return new EventResponse(
                event.getId(),
                event.getEventCode(),
                event.getEventName(),
                event.getDescription(),
                event.getVenue(),
                event.getEventDateTime(),
                event.getTicketPrice(),
                event.getTotalSeats(),
                event.getAvailableSeats()
        );
    }
}
