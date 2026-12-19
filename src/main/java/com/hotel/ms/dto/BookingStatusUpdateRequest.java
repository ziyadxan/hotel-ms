package com.hotel.ms.dto;

import com.hotel.ms.enums.BookingStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingStatusUpdateRequest {
    private BookingStatus status;
}