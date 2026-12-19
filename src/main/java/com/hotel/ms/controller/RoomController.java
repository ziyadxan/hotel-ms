package com.hotel.ms.controller;

import com.hotel.ms.dto.RoomRequest;
import com.hotel.ms.dto.RoomResponse;
import com.hotel.ms.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomservice;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RoomResponse addRoom(@RequestBody RoomRequest request) {
        return roomservice.addRoom(request);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<RoomResponse> getAllRooms() {
        return roomservice.getAllRooms();
    }

    @GetMapping("/{number}")
    @ResponseStatus(HttpStatus.OK)
    public RoomResponse getByRoomNumber(@PathVariable Integer number) {
        return roomservice.getByRoomNumber(number);
    }

    @PutMapping("/{number}")
    @ResponseStatus(HttpStatus.OK)
    public RoomResponse updateRoom(@PathVariable Integer number, @RequestBody RoomRequest request) {
        return roomservice.updateRoom(number, request);
    }

    @DeleteMapping("/{number}")
    @ResponseStatus(HttpStatus.OK)
    public RoomResponse deleteRoom(@PathVariable Integer number) {
        return roomservice.deleteRoom(number);
    }

}
