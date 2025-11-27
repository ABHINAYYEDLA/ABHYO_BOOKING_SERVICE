package com.playoclone.BookingService.service;

import com.playoclone.BookingService.dto.BookingDTO;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    BookingDTO createBooking(BookingDTO bookingDTO);
    List<BookingDTO> getBookingsByAcademyAndDate(Long academyId, LocalDate date);
}

