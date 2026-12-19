package com.hotel.ms.service.Impl;

import com.hotel.ms.dto.BookingRequest;
import com.hotel.ms.dto.BookingResponse;
import com.hotel.ms.entity.Booking;
import com.hotel.ms.entity.Room;
import com.hotel.ms.enums.BookingStatus;
import com.hotel.ms.enums.RoomStatus;
import com.hotel.ms.exception.BookingNotFoundException;
import com.hotel.ms.exception.InvalidBookingDateException;
import com.hotel.ms.exception.InvalidPersonSizeException;
import com.hotel.ms.exception.RoomNotFoundException;
import com.hotel.ms.exception.RoomUnavailableException;
import com.hotel.ms.mapper.BookingMapper;
import com.hotel.ms.repository.BookingRepository;
import com.hotel.ms.repository.RoomRepository;
import com.hotel.ms.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final BookingMapper bookingMapper;

    @Override
    public BookingResponse createBooking(BookingRequest request) {
        Room room = roomRepository.findByRoomNumber(request.getRoomNumber())
                .orElseThrow(() -> new RoomNotFoundException("Room with number " + request.getRoomNumber() + " not found"));

        if (room.getRoomStatus() == RoomStatus.MAINTENANCE) {
            throw new RoomUnavailableException("Room " + room.getRoomNumber() + " is under maintenance");
        }

        if (request.getCheckInDate() == null || request.getCheckOutDate() == null
                || !request.getCheckOutDate().isAfter(request.getCheckInDate())) {
            throw new InvalidBookingDateException("Check-out date must be after check-in date");
        }

        if (request.getNumberOfGuests() == null || request.getNumberOfGuests() < 1
                || request.getNumberOfGuests() > room.getGuestNumber()) {
            throw new InvalidPersonSizeException(
                    "Number of guests must be between 1 and " + room.getGuestNumber() + " for room " + room.getRoomNumber()
            );
        }

        boolean hasOverlappingBooking = bookingRepository
                .existsByRoomIdAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
                        room.getId(),
                        List.of(BookingStatus.BOOKED, BookingStatus.CHECKED_IN),
                        request.getCheckOutDate(),
                        request.getCheckInDate()
                );

        if (hasOverlappingBooking) {
            throw new RoomUnavailableException(
                    "Room " + room.getRoomNumber() + " is already booked for the selected date range"
            );
        }

        Booking booking = bookingMapper.toEntity(request, room);
        booking.setStatus(BookingStatus.BOOKED);
        booking.setCreatedAt(LocalDateTime.now());

        room.setRoomStatus(RoomStatus.OCCUPIED);
        room.setUpdatedAt(LocalDateTime.now());
        roomRepository.save(room);

        Booking savedBooking = bookingRepository.save(booking);
        return bookingMapper.toResponse(savedBooking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(bookingMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking with id " + id + " not found"));
        return bookingMapper.toResponse(booking);
    }

    @Override
    public BookingResponse updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking with id " + id + " not found"));

        booking.setStatus(status);
        booking.setUpdatedAt(LocalDateTime.now());

        Room room = booking.getRoom();
        if (status == BookingStatus.CHECKED_OUT || status == BookingStatus.CANCELLED) {
            boolean hasOtherActiveBooking = bookingRepository.findByRoomId(room.getId())
                    .stream()
                    .anyMatch(other -> !other.getId().equals(booking.getId())
                            && (other.getStatus() == BookingStatus.BOOKED || other.getStatus() == BookingStatus.CHECKED_IN));

            if (!hasOtherActiveBooking && room.getRoomStatus() != RoomStatus.MAINTENANCE) {
                room.setRoomStatus(RoomStatus.AVAILABLE);
                room.setUpdatedAt(LocalDateTime.now());
                roomRepository.save(room);
            }
        } else if (status == BookingStatus.BOOKED || status == BookingStatus.CHECKED_IN) {
            if (room.getRoomStatus() != RoomStatus.MAINTENANCE) {
                room.setRoomStatus(RoomStatus.OCCUPIED);
                room.setUpdatedAt(LocalDateTime.now());
                roomRepository.save(room);
            }
        }

        Booking updatedBooking = bookingRepository.save(booking);
        return bookingMapper.toResponse(updatedBooking);
    }

    @Override
    public BookingResponse cancelBooking(Long id) {
        return updateBookingStatus(id, BookingStatus.CANCELLED);
    }
}