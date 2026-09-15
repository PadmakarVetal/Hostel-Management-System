package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Student;

public interface StudentRepository extends JpaRepository<Student, String> {

	Optional<Student> findByMobileNumber(String mobileNumber);

	Optional<Student> findByEmail(String email);
	
	List<Student> findByRoomNumber(Integer roomNumber);

	Optional<Student> findByEmailAndMobileNumber(String email, String mobileNumber);


}
