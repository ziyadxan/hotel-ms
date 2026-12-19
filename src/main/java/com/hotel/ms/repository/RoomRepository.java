package com.hotel.ms.repository;

import com.hotel.ms.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room,Long> {
    boolean existsByRoomNumber(Integer number);
    Optional<Room> findByRoomNumber(Integer roomNumber);

}
