package com.example.demo.studentmapper;



import com.example.demo.model.Attendance;
import com.example.demo.readydto.AttendanceResponseDto;

public class AttendanceMapper {

    public static Attendance toEntity(AttendanceResponseDto d){

        Attendance a = new Attendance();
        a.setStudentPrn(d.getStudentPrn());
        a.setStudentName(d.getStudentName());
        a.setStatus(d.getStatus());

        return a;
    }
}

