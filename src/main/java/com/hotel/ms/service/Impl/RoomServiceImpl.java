package com.hotel.ms.service.Impl;

import com.hotel.ms.dto.RoomRequest;
import com.hotel.ms.dto.RoomResponse;
import com.hotel.ms.entity.Room;
import com.hotel.ms.enums.RoomStatus;
import com.hotel.ms.exception.DuplicateRoomNumberException;
import com.hotel.ms.exception.InvalidPersonSizeException;
import com.hotel.ms.exception.RoomAlreadyExistsException;
import com.hotel.ms.exception.RoomNotFoundException;
import com.hotel.ms.mapper.RoomMapper;
import com.hotel.ms.repository.RoomRepository;
import com.hotel.ms.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;

    @Override
    public RoomResponse addRoom(RoomRequest request) {
        if (roomRepository.existsByRoomNumber(request.getRoomNumber())) {
            throw new RoomAlreadyExistsException("Room with number " + request.getRoomNumber() + " already exists.");
        }

        if (request.getGuestNumber() == null || request.getGuestNumber() < 1 || request.getGuestNumber() > 4) {
            throw new InvalidPersonSizeException("Wrong person size " + request.getGuestNumber());
        }

        Room room = roomRepository.save(roomMapper.toEntity(request));
        return roomMapper.toResponse(room);
    }

    @Override
    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(roomMapper::toResponse)
                .toList();
    }

    @Override
    public RoomResponse getByRoomNumber(Integer number) {
        Room room = roomRepository.findByRoomNumber(number)
                .orElseThrow(() -> new RoomNotFoundException(number + " room number not found"));
        return roomMapper.toResponse(room);
    }

    @Override
    public RoomResponse updateRoom(Integer number, RoomRequest request) {
        Room room = roomRepository.findByRoomNumber(number)
                .orElseThrow(() -> new RoomNotFoundException(number + " room number not found"));

        if (request.getRoomNumber() != null && !request.getRoomNumber().equals(room.getRoomNumber())) {
            if (roomRepository.existsByRoomNumber(request.getRoomNumber())) {
                throw new DuplicateRoomNumberException("Room number " + request.getRoomNumber() + " is already in use.");
            }
        }

        if (request.getGuestNumber() == null || request.getGuestNumber() < 1 || request.getGuestNumber() > 4) {
            throw new InvalidPersonSizeException("Wrong person size " + request.getGuestNumber());
        }

        roomMapper.updateEntity(room, request);
        roomRepository.save(room);
        return roomMapper.toResponse(room);
    }

    @Override
    public RoomResponse deleteRoom(Integer number) {
        Room room = roomRepository.findByRoomNumber(number)
                .orElseThrow(() -> new RoomNotFoundException(number + " room number not found"));

        room.setRoomStatus(RoomStatus.MAINTENANCE);
        room.setUpdatedAt(LocalDateTime.now());
        roomRepository.save(room);
        return roomMapper.toResponse(room);
    }
}
