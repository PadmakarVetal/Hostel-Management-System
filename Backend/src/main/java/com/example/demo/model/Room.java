package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @Column(name = "room_number")
    private Integer roomNumber;

    @NotNull
    @Min(0)
    @Max(2) // 0=Ground, 1=First, 2=Second
    private Integer floor;

    @Column(nullable = false)
    private Integer capacity = 4;

    @Column(nullable = false)
    private Integer occupiedCount = 0;

    @Column(nullable = false)
    private Boolean available = true;

    public Room() {}

    public Room(Integer roomNumber, Integer floor) {
        this.roomNumber = roomNumber;
        this.floor = floor;
    }

    public void updateOccupancy(Integer count) {
        this.occupiedCount = count;
        this.available = count < capacity;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public Integer getFloor() {
        return floor;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getOccupiedCount() {
        return occupiedCount;
    }

    public Boolean getAvailable() {
        return available;
    }

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

	public void setFloor(Integer floor) {
		this.floor = floor;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public void setOccupiedCount(Integer occupiedCount) {
		this.occupiedCount = occupiedCount;
	}

	public void setAvailable(Boolean available) {
		this.available = available;
	}
    
}
