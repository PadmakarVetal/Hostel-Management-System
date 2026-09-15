	package com.example.demo.dto;
	
	public class TodayAttendanceDTO {
	
	    private Integer roomNumber;
	    private Integer presentCount;
	    private Integer absentCount;
	
	    public Integer getRoomNumber() {
	        return roomNumber;
	    }
	
	    public void setRoomNumber(Integer roomNumber) {
	        this.roomNumber = roomNumber;
	    }
	
	    public Integer getPresentCount() {
	        return presentCount;
	    }
	
	    public void setPresentCount(Integer presentCount) {
	        this.presentCount = presentCount;
	    }
	
	    public Integer getAbsentCount() {
	        return absentCount;
	    }
	
	    public void setAbsentCount(Integer absentCount) {
	        this.absentCount = absentCount;
	    }
	}
