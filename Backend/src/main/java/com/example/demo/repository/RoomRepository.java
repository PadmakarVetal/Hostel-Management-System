package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Room;

public interface RoomRepository extends JpaRepository<Room, Integer> {

    List<Room> findByFloor(Integer floor);

    List<Room> findByAvailableTrue();

    // 🔹 For auto-assign (sorted)
    List<Room> findByAvailableTrueOrderByRoomNumberAsc();
}
