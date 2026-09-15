package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.readydto.RoomRequestDto;
import com.example.demo.readydto.RoomResponseDto;
import com.example.demo.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin("*")
public class RoomController {

    private final ComplaintController complaintController;

	@Autowired
	private RoomService roomService;

    RoomController(ComplaintController complaintController) {
        this.complaintController = complaintController;
    }

	@PostMapping
	public ResponseEntity<RoomResponseDto> addRoom(@RequestBody RoomRequestDto dto) {

		return ResponseEntity.ok(roomService.addRoom(dto));
	}

	@GetMapping
	public ResponseEntity<List<RoomResponseDto>> getAll() {

		return ResponseEntity.ok(roomService.getAllRooms());
	}

	@GetMapping("/{room}")
	public ResponseEntity<RoomResponseDto> getRoom(@PathVariable Integer room) {

		return ResponseEntity.ok(roomService.getRoomByNumber(room));
	}

	@GetMapping("/floor/{floor}")
	public ResponseEntity<List<RoomResponseDto>> byFloor(@PathVariable Integer floor) {
		System.out.println("Controller");
		return ResponseEntity.ok(roomService.getRoomsByFloor(floor));
	}

	@GetMapping("/available")
	public ResponseEntity<List<RoomResponseDto>> available() {

		return ResponseEntity.ok(roomService.getAvailableRooms());
	}

	@GetMapping("/assign/available")
	public ResponseEntity<RoomResponseDto> autoAssign() {

		return ResponseEntity.ok(roomService.assignAvailableRoom());
	}

	@PutMapping("/{room}/occupancy/{count}")
	public ResponseEntity<RoomResponseDto> updateCount(@PathVariable Integer room, @PathVariable Integer count) {

		return ResponseEntity.ok(roomService.updateOccupiedCount(room, count));
	}
	@PutMapping("/allocate/{prn}")
	public ResponseEntity<String> allocate(@PathVariable String prn){
	    roomService.allocateRoomToStudent(prn);
	    return ResponseEntity.ok("Room allocated successfully");
	}

}
