package com.hotel.ms.service;

import com.hotel.ms.dto.RoomRequest;
import com.hotel.ms.dto.RoomResponse;
import java.util.List;

public interface RoomService {

    RoomResponse addRoom(RoomRequest request);

    List<RoomResponse> getAllRooms();

    RoomResponse getByRoomNumber(Integer number);

    RoomResponse updateRoom(Integer number, RoomRequest request);

    RoomResponse deleteRoom(Integer number);

}
