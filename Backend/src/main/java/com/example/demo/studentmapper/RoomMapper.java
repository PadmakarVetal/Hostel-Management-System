package com.example.demo.studentmapper;

import com.example.demo.model.Room;
import com.example.demo.readydto.RoomRequestDto;
import com.example.demo.readydto.RoomResponseDto;

public class RoomMapper {

    public static Room toEntity(RoomRequestDto d){

        Room r = new Room();

        r.setRoomNumber(d.getRoomNumber());
        r.setFloor(d.getFloor());

        return r;
    }

    public static RoomResponseDto toDto(Room r){

        RoomResponseDto d = new RoomResponseDto();
        System.out.println("toDto");
        d.setRoomNumber(r.getRoomNumber());
        d.setFloor(r.getFloor());
        d.setCapacity(r.getCapacity());
        d.setOccupiedCount(r.getOccupiedCount());
        d.setAvailable(r.getAvailable());
        
        return d;
    }
}
