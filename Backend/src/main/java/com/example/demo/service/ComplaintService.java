package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.readydto.ComplaintRequestDto;
import com.example.demo.readydto.ComplaintResponseDto;

public interface ComplaintService {

	ComplaintResponseDto registerComplaint(ComplaintRequestDto dto);

	List<ComplaintResponseDto> getComplaintsByStudent(String studentPrn);

	List<ComplaintResponseDto> getAllComplaints();

	List<ComplaintResponseDto> getComplaintsByStatus(String status);

	ComplaintResponseDto updateComplaintStatus(Long id, ComplaintResponseDto dto);

	List<RecentComplaintDTO> getRecentComplaints();
}
