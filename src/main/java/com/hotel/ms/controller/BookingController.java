package com.hotel.ms.controller;

import com.hotel.ms.dto.BookingRequest;
import com.hotel.ms.dto.BookingResponse;
import com.hotel.ms.dto.BookingStatusUpdateRequest;
import com.hotel.ms.enums.BookingStatus;
import com.hotel.ms.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public BookingResponse createBooking(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookingResponse getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.OK)
    public BookingResponse updateBookingStatus(
            @PathVariable Long id,
            @RequestParam BookingStatus status
    ) {
        return bookingService.updateBookingStatus(id, status);
    }

    @PatchMapping("/{id}/statusbody")
    @ResponseStatus(HttpStatus.OK)
    public BookingResponse updateBookingStatus(
            @PathVariable Long id,
            @RequestBody BookingStatusUpdateRequest request
    ) {
        return bookingService.updateBookingStatus(id, request.getStatus());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookingResponse cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }
}