package com.murilo.hotel_api.service;

import com.murilo.hotel_api.model.Room;
import com.murilo.hotel_api.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getRooms() {
        return roomRepository.findAll();
    }

    public Room findRoomById(String id) {
        Optional<Room> room = roomRepository.findById(id);
        if (room.isEmpty()) {
            throw new IllegalArgumentException("Room not found");
        }
        return room.get();
    }

    public Room createRoom(Room room) {
        if(roomRepository.findByRoomNumber(room.getRoomNumber()).isPresent()) {
            throw new IllegalArgumentException("Room already exists");
        }
        roomRepository.registerRoom(room);
        return room;
    }


}
