package com.playoclone.BookingService.mapper;

import com.playoclone.BookingService.dto.BookingDTO;
import com.playoclone.BookingService.entity.Booking;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-27T22:22:54+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_312 (Amazon.com Inc.)"
)
@Component
public class BookingMapperImpl implements BookingMapper {

    @Override
    public BookingDTO toDTO(Booking booking) {
        if ( booking == null ) {
            return null;
        }

        BookingDTO.BookingDTOBuilder bookingDTO = BookingDTO.builder();

        bookingDTO.id( booking.getId() );
        bookingDTO.academyId( booking.getAcademyId() );
        bookingDTO.bookedBy( booking.getBookedBy() );
        bookingDTO.startTime( booking.getStartTime() );
        bookingDTO.endTime( booking.getEndTime() );
        bookingDTO.paymentStatus( booking.getPaymentStatus() );
        bookingDTO.bookingStatus( booking.getBookingStatus() );

        return bookingDTO.build();
    }

    @Override
    public Booking toEntity(BookingDTO bookingDTO) {
        if ( bookingDTO == null ) {
            return null;
        }

        Booking.BookingBuilder booking = Booking.builder();

        booking.id( bookingDTO.getId() );
        booking.academyId( bookingDTO.getAcademyId() );
        booking.bookedBy( bookingDTO.getBookedBy() );
        booking.startTime( bookingDTO.getStartTime() );
        booking.endTime( bookingDTO.getEndTime() );
        booking.paymentStatus( bookingDTO.getPaymentStatus() );
        booking.bookingStatus( bookingDTO.getBookingStatus() );

        return booking.build();
    }
}
