package com.example.demo.studentmapper;



import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.model.Complaint;
import com.example.demo.readydto.ComplaintResponseDto;

public class DashboardComplaintMapper {

    public static ComplaintResponseDto toDto(Complaint c){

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

    public static RecentComplaintDTO toRecentDto(Complaint c){

        RecentComplaintDTO dto = new RecentComplaintDTO();

        dto.setRoomNumber(c.getRoomNumber());
        dto.setStudentName(c.getStudentName());
        dto.setComplaintType(c.getComplaintType());
        dto.setStatus(c.getStatus());

        return dto;
    }
}
