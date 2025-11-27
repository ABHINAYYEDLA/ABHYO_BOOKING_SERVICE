package com.playoclone.BookingService.dto;

import lombok.Data;

@Data
public class CourtDTO {
    private Long id;
    private Integer courtNumber;
    private boolean available;   // static availability
}
