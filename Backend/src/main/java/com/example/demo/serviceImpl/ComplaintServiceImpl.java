package com.example.demo.serviceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.exception.ComplaintNotFoundException;
import com.example.demo.model.Complaint;
import com.example.demo.readydto.ComplaintRequestDto;
import com.example.demo.readydto.ComplaintResponseDto;
import com.example.demo.repository.ComplaintRepository;
import com.example.demo.service.ComplaintService;
import com.example.demo.studentmapper.ComplaintMapper;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintServiceImpl(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    // Register complaint
    @Override
    public ComplaintResponseDto registerComplaint(ComplaintRequestDto dto) {

        Complaint complaint = ComplaintMapper.toEntity(dto);

        return ComplaintMapper.toDto(
                complaintRepository.save(complaint)
        );
    }

    // Student complaints
    @Override
    public List<ComplaintResponseDto> getComplaintsByStudent(String studentPrn) {

        return complaintRepository.findByStudentPrn(studentPrn)
                .stream()
                .map(ComplaintMapper::toDto)
                .collect(Collectors.toList());
    }

    // All complaints
    @Override
    public List<ComplaintResponseDto> getAllComplaints() {

        return complaintRepository.findAll()
                .stream()
                .map(ComplaintMapper::toDto)
                .collect(Collectors.toList());
    }

    // By status
    @Override
    public List<ComplaintResponseDto> getComplaintsByStatus(String status) {

        return complaintRepository.findByStatus(status)
                .stream()
                .map(ComplaintMapper::toDto)
                .collect(Collectors.toList());
    }

    // Update status
    @Override
    public ComplaintResponseDto updateComplaintStatus(Long id, ComplaintResponseDto dto) {

        Complaint existing = complaintRepository.findById(id)
                .orElseThrow(() ->
                        new ComplaintNotFoundException("Complaint not found: " + id));

        existing.setStatus(dto.getStatus());
        existing.setAdminRemarks(dto.getAdminRemarks());
        existing.setHandledBy(dto.getHandledBy());

        if ("COMPLETED".equalsIgnoreCase(dto.getStatus())) {
            existing.setResolvedDate(LocalDate.now());
        }

        return ComplaintMapper.toDto(
                complaintRepository.save(existing)
        );
    }

    // Dashboard recent
    @Override
    public List<RecentComplaintDTO> getRecentComplaints() {
        return complaintRepository.getRecentComplaints();
    }
}
