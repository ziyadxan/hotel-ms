package com.hotel.ms.repository;

import com.hotel.ms.entity.Booking;
import com.hotel.ms.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByRoomId(Long roomId);

    boolean existsByRoomIdAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
            Long roomId,
            List<BookingStatus> statuses,
            LocalDate checkOutDate,
            LocalDate checkInDate
    );
}