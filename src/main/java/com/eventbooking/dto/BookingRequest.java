
package com.eventbooking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class BookingRequest {

    @NotNull
    private Long eventId;

    @NotNull
    @Min(1)
    private Integer ticketCount;
}
