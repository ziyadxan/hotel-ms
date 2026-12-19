package com.hotel.ms.dto;

import com.hotel.ms.enums.RoomStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequest {

    private Integer roomNumber;

    private Integer guestNumber;

    private RoomStatus roomStatus;

}
