
package com.eventbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class EventRequest {

    @NotBlank
    private String eventCode;

    @NotBlank
    private String eventName;

    private String description;

    @NotBlank
    private String venue;

    @NotNull
    @Future
    private LocalDateTime eventDateTime;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal ticketPrice;

    @NotNull
    @Min(1)
    private Integer totalSeats;
}
