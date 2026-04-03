package com.murilo.hotel_api.repository;

import com.murilo.hotel_api.model.Room;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RoomRepository {

    private List<Room> rooms = new ArrayList<>();


    public List<Room> findAll() {
        return rooms;
    }

    public Room registerRoom(Room room) {
        rooms.add(room);
        return room;
    }

    public Optional<Room> findById(String id) {
        for(Room room : rooms) {
            if(room.getId().equals(id)) {
                return Optional.of(room);
            }
        }
        return Optional.empty();
    }

    public Optional<Room> findByRoomNumber(Integer roomNumber) {
        for(Room room : rooms) {
            if(room.getRoomNumber().equals(roomNumber)) {
                return Optional.of(room);
            }
        }
        return Optional.empty();

    }
}
