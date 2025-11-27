package com.playoclone.BookingService.service.impl;

import com.playoclone.BookingService.client.AcademyClient;
import com.playoclone.BookingService.dto.BookingDTO;
import com.playoclone.BookingService.dto.CourtDTO;
import com.playoclone.BookingService.entity.Booking;
import com.playoclone.BookingService.repository.BookingRepository;
import com.playoclone.BookingService.service.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private AcademyClient academyClient;

    @Override
    @Transactional
    public BookingDTO createBooking(BookingDTO bookingDTO) {

        // 1️⃣ Fetch all courts from AcademyService
        List<CourtDTO> courts = academyClient.getCourtsByAcademyId(bookingDTO.getAcademyId());
        if (courts.isEmpty()) {
            throw new RuntimeException("Invalid Academy ID");
        }

        log.info("courts fetched: {}", courts);

        // 2️⃣ Find the court by courtNumber
        CourtDTO courtToBook = courts.stream()
                .filter(c -> Objects.equals(c.getCourtNumber(), bookingDTO.getCourtNumber()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Court number does not exist in this academy"));

        // 3️⃣ Check static availability
        if (!courtToBook.isAvailable()) {
            throw new RuntimeException("Court is not available");
        }

        // 4️⃣ Check overlapping bookings
        boolean overlap = bookingRepository.existsByCourtIdAndTimeOverlap(
                courtToBook.getId(),
                bookingDTO.getStartTime(),
                bookingDTO.getEndTime()
        );
        if (overlap) {
            throw new RuntimeException("Court already booked for selected time slot");
        }



// 5️⃣ Save booking using internal courtId
        Booking booking = Booking.builder()
                .academyId(bookingDTO.getAcademyId())
                .courtId(courtToBook.getId()) // internal mapping
                .bookedBy(bookingDTO.getBookedBy())
                .startTime(bookingDTO.getStartTime())
                .endTime(bookingDTO.getEndTime())
                .paymentStatus("PENDING")
                .bookingStatus("CONFIRMED")
                .build();

        Booking saved = bookingRepository.save(booking);
        return toDTO(saved);
    }

    @Override
    public List<BookingDTO> getBookingsByAcademyAndDate(Long academyId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);

        return bookingRepository
                .findByAcademyIdAndStartTimeBetween(academyId, startOfDay, endOfDay)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private BookingDTO toDTO(Booking booking) {
        List<CourtDTO> courts = academyClient.getCourtsByAcademyId(booking.getAcademyId());
        // Find the court matching the internal courtId
        CourtDTO court = courts.stream()
                .filter(c -> c.getId().equals(booking.getCourtId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Court not found"));
        return BookingDTO.builder()
                .id(booking.getId())
                .academyId(booking.getAcademyId())
                .courtNumber(court.getCourtNumber()) // ✅ send correct courtNumber
                .bookedBy(booking.getBookedBy())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .paymentStatus(booking.getPaymentStatus())
                .bookingStatus(booking.getBookingStatus())
                .build();
    }
}
