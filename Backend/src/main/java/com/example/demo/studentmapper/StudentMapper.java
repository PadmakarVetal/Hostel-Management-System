package com.example.demo.studentmapper;

import com.example.demo.model.Student;
import com.example.demo.readydto.StudentRequestDto;
import com.example.demo.readydto.StudentResponseDto;

public class StudentMapper {

    public static Student toEntity(StudentRequestDto d){

        Student s = new Student();

        s.setPrnNumber(d.getPrnNumber());
        s.setName(d.getName());
        s.setCourse(d.getCourse());
        s.setYear(d.getYear());
        s.setMobileNumber(d.getMobileNumber());
        s.setEmail(d.getEmail());
        s.setParentName(d.getParentName());
        s.setParentMobile(d.getParentMobile());
        s.setAddress(d.getAddress());

        return s;
    }

    public static StudentResponseDto toDto(Student s){

        StudentResponseDto d = new StudentResponseDto();

        d.setPrnNumber(s.getPrnNumber());
        d.setName(s.getName());
        d.setCourse(s.getCourse());
        d.setYear(s.getYear());
        d.setMobileNumber(s.getMobileNumber());
        d.setEmail(s.getEmail());
        d.setParentName(s.getParentName());
        d.setParentMobile(s.getParentMobile());
        d.setAddress(s.getAddress());
        d.setActiveStatus(s.getActiveStatus());
        d.setAdmissionDate(s.getAdmissionDate());
        d.setRoomNumber(s.getRoomNumber());

        return d;
    }
}
