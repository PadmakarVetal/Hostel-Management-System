package com.example.demo.service;

import java.util.List;

import com.example.demo.readydto.AttendanceResponseDto;

public interface AttendanceService {

	List<AttendanceResponseDto> getTodayAttendance(Integer roomNumber);

	void saveTodayAttendance(List<AttendanceResponseDto> list);

//	Optional<Attendance> findByRoomNumberAndStudentPrnAndDate(Integer roomNumber, String studentPrn, LocalDate date);
}
