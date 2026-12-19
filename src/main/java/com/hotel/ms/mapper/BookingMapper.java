package com.hotel.ms.mapper;

import com.hotel.ms.dto.BookingRequest;
import com.hotel.ms.dto.BookingResponse;
import com.hotel.ms.entity.Booking;
import com.hotel.ms.entity.Room;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public Booking toEntity(BookingRequest request, Room room) {
        if (request == null) {
            return null;
        }

        Booking booking = new Booking();
        booking.setCustomerFirstName(request.getCustomerFirstName());
        booking.setCustomerLastName(request.getCustomerLastName());
        booking.setCustomerEmail(request.getCustomerEmail());
        booking.setCustomerPhoneNumber(request.getCustomerPhoneNumber());
        booking.setRoom(room);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setNumberOfGuests(request.getNumberOfGuests());
        return booking;
    }

    public BookingResponse toResponse(Booking booking) {
        if (booking == null) {
            return null;
        }

        Long roomId = booking.getRoom() != null ? booking.getRoom().getId() : null;
        Integer roomNumber = booking.getRoom() != null ? booking.getRoom().getRoomNumber() : null;

        return new BookingResponse(
                booking.getId(),
                booking.getCustomerFirstName(),
                booking.getCustomerLastName(),
                booking.getCustomerEmail(),
                booking.getCustomerPhoneNumber(),
                roomId,
                roomNumber,
                booking.getCheckInDate(),
                booking.getCheckOutDate(),
                booking.getNumberOfGuests(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }
}