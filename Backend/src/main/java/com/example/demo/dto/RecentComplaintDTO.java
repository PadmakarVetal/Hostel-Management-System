package com.example.demo.dto;

public class RecentComplaintDTO {

    private Integer roomNumber;
    private String studentName;
    private String complaintType;
    private String status;
    public RecentComplaintDTO(Integer roomNumber, String studentName, String complaintType, String status) {
        this.roomNumber = roomNumber;
        this.studentName = studentName;
        this.complaintType = complaintType;
        this.status = status;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public RecentComplaintDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
