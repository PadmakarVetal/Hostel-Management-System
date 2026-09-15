

package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DashboardSummaryDTO;
import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.dto.TodayAttendanceDTO;
import com.example.demo.model.Complaint;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.ComplaintRepository;
import com.example.demo.repository.FeeRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private FeeRepository feeRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    // ---------------- DASHBOARD SUMMARY ----------------
    @Override
    public DashboardSummaryDTO getDashboardSummary() {

        DashboardSummaryDTO dto = new DashboardSummaryDTO();

        dto.setTotalStudents(studentRepository.count());
        dto.setTotalRooms(roomRepository.count());
        dto.setPendingComplaints(
                complaintRepository.countByStatus("OPEN")
        );

        Double totalDue = feeRepository.sumDueAmount();
        dto.setTotalFeeDue(totalDue != null ? totalDue : 0.0);

        return dto;
    }

    // ---------------- RECENT COMPLAINTS ----------------
    @Override
    public List<RecentComplaintDTO> getRecentComplaints() {

        List<Complaint> complaints =
                complaintRepository.findTop5ByOrderByCreatedDateDesc();

        return complaints.stream().map(c -> {
            RecentComplaintDTO dto = new RecentComplaintDTO();
          
            dto.setRoomNumber(c.getRoomNumber());
            dto.setStudentName(c.getStudentName());
            dto.setComplaintType(c.getComplaintType());
            dto.setStatus(c.getStatus());

            return dto;
        }).collect(Collectors.toList());
    }

	@Override
	public List<TodayAttendanceDTO> getTodayAttendance() {
		// TODO Auto-generated method stub
		return null;
	}
}

    
