package com.hotel.ms.service;

import com.hotel.ms.dto.BookingRequest;
import com.hotel.ms.dto.BookingResponse;
import com.hotel.ms.enums.BookingStatus;
import java.util.List;

public interface BookingService {

    BookingResponse createBooking(BookingRequest request);

    List<BookingResponse> getAllBookings();

    BookingResponse getBookingById(Long id);

    BookingResponse updateBookingStatus(Long id, BookingStatus status);

    BookingResponse cancelBooking(Long id);
}