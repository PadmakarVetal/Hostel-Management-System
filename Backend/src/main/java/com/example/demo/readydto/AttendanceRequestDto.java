package com.example.demo.readydto;

import java.time.LocalDate;

public class AttendanceRequestDto {

    private Integer roomNumber;
    private LocalDate date;

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
