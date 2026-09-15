package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	List<Attendance> findByRoomNumberAndDate(Integer roomNumber, LocalDate date);

	boolean existsByStudentPrnAndDate(String studentPrn, LocalDate date);

	List<Attendance> findByDate(LocalDate date);

	Optional<Attendance> findByRoomNumberAndStudentPrnAndDate(Integer roomNumber, String studentPrn, LocalDate date);

}
