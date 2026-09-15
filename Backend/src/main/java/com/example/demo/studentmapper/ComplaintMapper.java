package com.example.demo.studentmapper;



import java.time.LocalDate;

import com.example.demo.model.Complaint;
import com.example.demo.readydto.ComplaintRequestDto;
import com.example.demo.readydto.ComplaintResponseDto;

public class ComplaintMapper {

    public static Complaint toEntity(ComplaintRequestDto dto) {

        Complaint c = new Complaint();

        c.setStudentName(dto.getStudentName());
        c.setStudentPrn(dto.getStudentPrn());
        c.setRoomNumber(dto.getRoomNumber());
        c.setComplaintType(dto.getComplaintType());
        c.setDescription(dto.getDescription());
        c.setStatus("OPEN");
        c.setCreatedDate(LocalDate.now());

        return c;
    }

    public static ComplaintResponseDto toDto(Complaint c) {

        ComplaintResponseDto dto = new ComplaintResponseDto();

        dto.setComplaintId(c.getComplaintId());
        dto.setStudentName(c.getStudentName());
        dto.setStudentPrn(c.getStudentPrn());
        dto.setRoomNumber(c.getRoomNumber());
        dto.setComplaintType(c.getComplaintType());
        dto.setDescription(c.getDescription());
        dto.setStatus(c.getStatus());
        dto.setCreatedDate(c.getCreatedDate());
        dto.setResolvedDate(c.getResolvedDate());
        dto.setAdminRemarks(c.getAdminRemarks());
        dto.setHandledBy(c.getHandledBy());

        return dto;
    }
}
