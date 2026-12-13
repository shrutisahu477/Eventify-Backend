
package com.eventbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventResponse {

    private Long id;
    private String eventCode;
    private String eventName;
    private String description;
    private String venue;
    private LocalDateTime eventDateTime;
    private BigDecimal ticketPrice;
    private Integer totalSeats;
    private Integer availableSeats;
}
