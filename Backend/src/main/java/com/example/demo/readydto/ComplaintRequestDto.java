package com.example.demo.readydto;



public class ComplaintRequestDto {

    private String studentName;
    private String studentPrn;
    private Integer roomNumber;
    private String complaintType;
    private String description;
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getStudentPrn() {
		return studentPrn;
	}
	public void setStudentPrn(String studentPrn) {
		this.studentPrn = studentPrn;
	}
	public Integer getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}
	public String getComplaintType() {
		return complaintType;
	}
	public void setComplaintType(String complaintType) {
		this.complaintType = complaintType;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

   
}
