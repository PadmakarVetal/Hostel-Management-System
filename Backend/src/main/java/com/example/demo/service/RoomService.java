package com.example.demo.service;

import java.util.List;

import com.example.demo.readydto.RoomRequestDto;
import com.example.demo.readydto.RoomResponseDto;

public interface RoomService {

	RoomResponseDto addRoom(RoomRequestDto dto);

	RoomResponseDto getRoomByNumber(Integer roomNumber);

	List<RoomResponseDto> getAllRooms();

	List<RoomResponseDto> getRoomsByFloor(Integer floor);

	List<RoomResponseDto> getAvailableRooms();

	RoomResponseDto updateOccupiedCount(Integer roomNumber, Integer count);

	RoomResponseDto assignAvailableRoom();
	
	void allocateRoomToStudent(String prn);

}
