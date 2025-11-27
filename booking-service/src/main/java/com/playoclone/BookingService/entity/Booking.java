package com.playoclone.BookingService.entity;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long academyId;     // reference to Academy Service
    private Long courtId;       // reference to Court
    private String bookedBy;    // username or userId

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @Column(nullable = false)
    private String paymentStatus;

    @Column(nullable = false)// e.g., "PENDING", "PAID", "FAILED"
    private String bookingStatus;   // e.g., "CONFIRMED", "CANCELLED"
}
