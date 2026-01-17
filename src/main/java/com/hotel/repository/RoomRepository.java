package com.hotel.repository;

import com.hotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    // Поиск по типу или номеру
    @Query("SELECT r FROM Room r WHERE lower(r.type) LIKE lower(concat('%', :keyword, '%')) OR r.roomNumber LIKE %:keyword%")
    List<Room> searchRooms(@Param("keyword") String keyword);
}