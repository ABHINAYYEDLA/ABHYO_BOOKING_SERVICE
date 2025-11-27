package com.playoclone.BookingService.mapper;

import com.playoclone.BookingService.dto.BookingDTO;
import com.playoclone.BookingService.entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);
    BookingDTO toDTO(Booking booking);
    Booking toEntity(BookingDTO bookingDTO);
}
