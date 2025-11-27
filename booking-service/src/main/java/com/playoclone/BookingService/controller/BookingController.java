package com.playoclone.BookingService.controller;

import com.playoclone.BookingService.dto.BookingDTO;
import com.playoclone.BookingService.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
    }
    @GetMapping("/academy/{academyId}/date/{date}")
    public ResponseEntity<List<BookingDTO>> getBookingsByAcademyAndDate(
            @PathVariable Long academyId,
            @PathVariable String date) {
        return ResponseEntity.ok(bookingService.getBookingsByAcademyAndDate(academyId, LocalDate.parse(date)));
    }
}

