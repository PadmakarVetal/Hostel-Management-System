package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.InvalidRoomException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.RoomCapacityExceededException;
import com.example.demo.model.Fee;
import com.example.demo.model.Room;
import com.example.demo.model.Student;
import com.example.demo.readydto.RoomRequestDto;
import com.example.demo.readydto.RoomResponseDto;
import com.example.demo.repository.FeeRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.RoomService;
import com.example.demo.studentmapper.RoomMapper;

import jakarta.transaction.Transactional;

@Service
public class RoomServiceImpl implements RoomService {

	@Autowired
	private RoomRepository roomRepository;
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private FeeRepository feeRepository;


	@Override
	public RoomResponseDto addRoom(RoomRequestDto dto) {

		if (roomRepository.existsById(dto.getRoomNumber())) {
			throw new InvalidRoomException("Room already exists");
		}

		Room room = RoomMapper.toEntity(dto);

		return RoomMapper.toDto(roomRepository.save(room));
	}

	@Override
	public RoomResponseDto getRoomByNumber(Integer roomNumber) {

		Room r = roomRepository.findById(roomNumber).orElseThrow(() -> new ResourceNotFoundException("Room not found"));

		return RoomMapper.toDto(r);
	}

	@Override
	public List<RoomResponseDto> getAllRooms() {

		return roomRepository.findAll().stream().map(RoomMapper::toDto).toList();
	}

	@Override
	public List<RoomResponseDto> getRoomsByFloor(Integer floor) {

		return roomRepository.findByFloor(floor).stream().map(RoomMapper::toDto).toList();
	}

	@Override
	public List<RoomResponseDto> getAvailableRooms() {

		roomRepository.findByAvailableTrue().stream().map(RoomMapper::toDto).forEach(System.out::println);
//		System.out.println(demo);
		return null;
	}

	@Override
	public RoomResponseDto assignAvailableRoom() {

		List<Room> rooms = roomRepository.findByAvailableTrueOrderByRoomNumberAsc();

		if (rooms.isEmpty()) {
			throw new InvalidRoomException("No rooms available");
		}

		return RoomMapper.toDto(rooms.get(0));
	}

	@Override
	public RoomResponseDto updateOccupiedCount(Integer roomNumber, Integer count) {

		if (count < 0) {
			throw new InvalidRoomException("Negative count");
		}

		Room room = roomRepository.findById(roomNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Room not found"));

		if (count > room.getCapacity()) {

			Room suggested = roomRepository.findByAvailableTrueOrderByRoomNumberAsc().get(0);

			throw new RoomCapacityExceededException("Room full. Try room " + suggested.getRoomNumber());
		}

		room.updateOccupancy(count);

		return RoomMapper.toDto(roomRepository.save(room));
	}
	@Transactional
	public void allocateRoomToStudent(String prn){

	    Student student = studentRepository.findById(prn)
	        .orElseThrow(() -> new RuntimeException("Student not found"));

	    if(student.getRoomNumber() != null){
	        throw new RuntimeException("Room already allocated");
	    }

	    Room room = roomRepository
	        .findByAvailableTrueOrderByRoomNumberAsc()
	        .stream()
	        .findFirst()
	        .orElseThrow(() -> new RuntimeException("No rooms available"));

	    // assign room to student
	    student.setRoomNumber(room.getRoomNumber());
	    studentRepository.save(student);

	    // update occupancy
	    room.updateOccupancy(room.getOccupiedCount() + 1);
	    roomRepository.save(room);

	    // 🔥 create fee record
	    Fee fee = new Fee();
	    fee.setPrnNumber(student.getPrnNumber());
	    fee.setStudentName(student.getName());
	    fee.setMobileNumber(student.getMobileNumber());
	    fee.setRoomNumber(room.getRoomNumber());
	    fee.setPaidAmount(0.0);

	    feeRepository.save(fee);
	}

}
