package com.murilo.hotel_api.controller;

import com.murilo.hotel_api.model.Room;
import com.murilo.hotel_api.repository.RoomRepository;
import com.murilo.hotel_api.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/room")
@RestController
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Room> getAllRooms(){
        return roomService.getRooms();
    }

    @PostMapping
    public Room createRoom(@RequestBody Room room){
        return roomService.createRoom(room);
    }

    @GetMapping("/{id}")
    public Room findRoomById(@PathVariable String id) {
        return roomService.findRoomById(id);
    }

}
