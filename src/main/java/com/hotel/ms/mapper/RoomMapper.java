package com.hotel.ms.mapper;

import com.hotel.ms.dto.RoomRequest;
import com.hotel.ms.dto.RoomResponse;
import com.hotel.ms.entity.Room;
import com.hotel.ms.enums.RoomStatus;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class RoomMapper {

    public Room toEntity(RoomRequest request) {
        if (request == null) {
            return null;
        }

        Room room = new Room();
        room.setRoomNumber(request.getRoomNumber());
        room.setGuestNumber(request.getGuestNumber());
        room.setRoomStatus(request.getRoomStatus() != null ? request.getRoomStatus() : RoomStatus.AVAILABLE);
        room.setCreatedAt(LocalDateTime.now());
        return room;
    }

    public RoomResponse toResponse(Room room) {
        if (room == null) {
            return null;
        }
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getGuestNumber(),
                room.getRoomStatus(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        );
    }

    public void updateEntity(Room room, RoomRequest request) {
        if (room == null || request == null) {
            return;
        }
        if (request.getRoomNumber() != null) {
            room.setRoomNumber(request.getRoomNumber());
        }
        if (request.getGuestNumber() != null) {
            room.setGuestNumber(request.getGuestNumber());
        }
        if (request.getRoomStatus() != null) {
            room.setRoomStatus(request.getRoomStatus());
        }
        room.setUpdatedAt(LocalDateTime.now());
    }
}