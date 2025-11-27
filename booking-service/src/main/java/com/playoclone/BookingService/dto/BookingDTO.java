package com.playoclone.BookingService.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDTO {
    private Long id;
    private Long academyId;
    private Integer courtNumber;
    private String bookedBy;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String paymentStatus;
    private String bookingStatus;
}
