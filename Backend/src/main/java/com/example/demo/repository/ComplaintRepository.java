

package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.model.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // Student side: view own complaints
    List<Complaint> findByStudentPrn(String studentPrn);

    // Admin side: view by status
    List<Complaint> findByStatus(String status);

	List<Complaint> findTop5ByOrderByCreatedDateDesc();

	long countByStatus(String string);
	@Query("SELECT new com.example.demo.dto.RecentComplaintDTO(c.roomNumber, c.studentName, c.complaintType, c.status) FROM Complaint c ORDER BY c.complaintId DESC\r\n"
			+ "")
	List<RecentComplaintDTO> getRecentComplaints();
	List<Complaint> findAllByOrderByComplaintIdDesc();

}

