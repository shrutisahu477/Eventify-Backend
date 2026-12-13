# Eventify – Event Ticket Booking System
# Test Report

## 1. Introduction

This document describes the testing performed on the Eventify Event Ticket Booking System.

The purpose of testing was to verify the application's functionality, business rules, authentication, authorization, and backend service logic.

## 2. Testing Tools and Technologies

- JUnit 5 – Unit testing
- Mockito – Mocking dependencies
- Spring Boot – Backend application
- Postman – API testing
- MySQL – Database verification

## 3. Automated Testing

The backend automated test suite was executed successfully.

**Test execution result:**
- Total tests: 23
- Passed: 23
- Failed: 0
- Errors: 0

## 4. Functional Testing

The following application features were manually tested:

| Feature | Testing performed |
|---|---|
| User Registration | Verified new user registration |
| User Login | Verified login functionality |
| JWT Authentication | Checked authenticated API access |
| Role-Based Authorization | Verified Admin and Customer permissions |
| Event Creation | Tested event creation by Admin |
| Event Listing | Verified event retrieval |
| Event Update | Tested event modification |
| Event Deletion | Tested event deletion |
| Ticket Booking | Verified ticket booking |
| My Bookings | Checked user booking records |
| Booking Cancellation | Tested cancellation functionality |
| Seat Management | Verified seat updates after booking and cancellation |

## 5. Authorization Testing

- Admin access to event management operations was verified.
- Customer access restrictions were checked.
- Unauthorized event creation attempts by a Customer were rejected.

## 6. Business Rule Verification

The following business rules were checked during development and testing:

- Ticket quantity must be at least one.
- Booking quantity must not exceed available seats.
- Users cannot book past events.
- Booking records maintain relevant booking information.
- Cancellation restores the available seats.
- Users can cancel only their own eligible bookings.
- A booking cannot be cancelled more than once.

## 7. Test Summary

The automated backend test suite completed with 23 passing tests and no reported failures.

Manual API and application testing was also performed to verify the major user and admin workflows.

## 8. Conclusion

Testing helped verify the main functionality of Eventify, including user authentication, event management, ticket booking, cancellation, and seat availability management.

The application was run and tested during development, and the automated backend test suite passed successfully.