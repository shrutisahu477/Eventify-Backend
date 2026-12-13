
package com.eventbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.eventbooking.enums.BookingStatus;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {

    private Long bookingId;
    private Long eventId;
    private String eventName;
    private Integer ticketCount;
    private BigDecimal totalPrice;
    private LocalDateTime bookingTime;
    private BookingStatus status;
}
