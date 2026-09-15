package com.example.demo.readydto;

import org.springframework.stereotype.Component;

@Component
public class RoomResponseDto {

    private Integer roomNumber;
    private Integer floor;
    private Integer capacity;
    private Integer occupiedCount;
    private Boolean available;
	public Integer getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}
	public Integer getFloor() {
		return floor;
	}
	public void setFloor(Integer floor) {
		this.floor = floor;
	}
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	public Integer getOccupiedCount() {
		return occupiedCount;
	}
	public void setOccupiedCount(Integer occupiedCount) {
		this.occupiedCount = occupiedCount;
	}
	public Boolean getAvailable() {
		return available;
	}
	public void setAvailable(Boolean available) {
		this.available = available;
	}

 
}
