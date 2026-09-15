package com.example.demo.service;

import java.util.List;

import com.example.demo.readydto.StudentRequestDto;
import com.example.demo.readydto.StudentResponseDto;

public interface StudentService {

 StudentResponseDto addStudent(StudentRequestDto dto);

 StudentResponseDto updateStudent(String prn, StudentRequestDto dto);

 StudentResponseDto getStudentByPrn(String prn);

 List<StudentResponseDto> getAllStudents();

 StudentResponseDto assignRoom(String prn, Integer room);
}
