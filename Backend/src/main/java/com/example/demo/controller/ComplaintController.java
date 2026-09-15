package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.readydto.ComplaintRequestDto;
import com.example.demo.readydto.ComplaintResponseDto;
import com.example.demo.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin("*")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // ================= STUDENT SIDE =================

    // Register complaint
    @PostMapping
    public ComplaintResponseDto registerComplaint(@RequestBody ComplaintRequestDto dto) {
        return complaintService.registerComplaint(dto);
    }

    // View own complaints
    @GetMapping("/student/{studentPrn}")
    public List<ComplaintResponseDto> getByStudent(@PathVariable String studentPrn) {
        return complaintService.getComplaintsByStudent(studentPrn);
    }

    // ================= ADMIN SIDE =================

    // View all complaints
    @GetMapping
    public List<ComplaintResponseDto> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    // View complaints by status
    @GetMapping("/status/{status}")
    public List<ComplaintResponseDto> getByStatus(@PathVariable String status) {
        return complaintService.getComplaintsByStatus(status);
    }

    // Update complaint
    @PutMapping("/{complaintId}")
    public ComplaintResponseDto updateStatus(
            @PathVariable Long complaintId,
            @RequestBody ComplaintResponseDto dto) {

        return complaintService.updateComplaintStatus(complaintId, dto);
    }
}
