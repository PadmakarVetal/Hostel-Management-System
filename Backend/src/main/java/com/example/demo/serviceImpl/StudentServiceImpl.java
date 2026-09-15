package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.DuplicateStudentException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Student;
import com.example.demo.readydto.StudentRequestDto;
import com.example.demo.readydto.StudentResponseDto;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import com.example.demo.studentmapper.StudentMapper;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ADD STUDENT
    @Override
    public StudentResponseDto addStudent(StudentRequestDto dto) {

        if (studentRepository.existsById(dto.getPrnNumber())) {
            throw new DuplicateStudentException(
                "Student already exists with PRN: " + dto.getPrnNumber());
        }

        studentRepository.findByMobileNumber(dto.getMobileNumber())
            .ifPresent(s -> {
                throw new DuplicateStudentException("Mobile already used");
            });

        studentRepository.findByEmail(dto.getEmail())
            .ifPresent(s -> {
                throw new DuplicateStudentException("Email already used");
            });

        Student student = StudentMapper.toEntity(dto);

        Student saved = studentRepository.save(student);

        return StudentMapper.toDto(saved);
    }

    // UPDATE STUDENT
    @Override
    public StudentResponseDto updateStudent(String prn, StudentRequestDto dto) {

        Student existing = studentRepository.findById(prn)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with PRN: " + prn));

        existing.setName(dto.getName());
        existing.setCourse(dto.getCourse());
        existing.setYear(dto.getYear());
        existing.setMobileNumber(dto.getMobileNumber());
        existing.setEmail(dto.getEmail());
        existing.setParentName(dto.getParentName());
        existing.setParentMobile(dto.getParentMobile());
        existing.setAddress(dto.getAddress());

        return StudentMapper.toDto(studentRepository.save(existing));
    }

    // GET BY PRN
    @Override
    public StudentResponseDto getStudentByPrn(String prn) {

        Student s = studentRepository.findById(prn)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with PRN: " + prn));

        return StudentMapper.toDto(s);
    }

    // GET ALL
    @Override
    public List<StudentResponseDto> getAllStudents() {

        return studentRepository.findAll()
            .stream()
            .map(StudentMapper::toDto)
            .collect(Collectors.toList());
    }

    // ASSIGN ROOM
    @Override
    public StudentResponseDto assignRoom(String prn, Integer room) {

        Student s = studentRepository.findById(prn)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with PRN: " + prn));

        if (s.getRoomNumber() != null) {
            throw new RuntimeException("Student already has room");
        }

        s.setRoomNumber(room);

        return StudentMapper.toDto(studentRepository.save(s));
    }
}
