package com.hotel.repository;

import com.hotel.entity.Booking;
import com.hotel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserOrderByCheckInDateDesc(User user);

    @Query("SELECT AVG(cast(b.checkOutDate - b.checkInDate as double)) FROM Booking b")
    Double getAverageBookingDuration();

    @Query("SELECT r.type, COUNT(b) FROM Booking b JOIN b.room r GROUP BY r.type")
    List<Object[]> countBookingsByType();
}