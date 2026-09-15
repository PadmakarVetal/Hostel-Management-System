package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.readydto.AttendanceResponseDto;
import com.example.demo.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin("*")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service){
        this.service = service;
    }

    // get students for room (today)
    @GetMapping("/room/{room}")
    public List<AttendanceResponseDto> today(@PathVariable Integer room){
        return service.getTodayAttendance(room);
    }

    // save attendance
    @PostMapping
    public String save(@RequestBody List<AttendanceResponseDto> list){
        service.saveTodayAttendance(list);
        return "Attendance saved";
    }
}
