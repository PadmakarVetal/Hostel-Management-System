package com.example.demo.readydto;

public class AttendanceResponseDto {

	private String studentPrn;
	private String studentName;
	private String status;
	private Integer roomNumber;

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getStudentPrn() {
		return studentPrn;
	}

	public void setStudentPrn(String studentPrn) {
		this.studentPrn = studentPrn;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
