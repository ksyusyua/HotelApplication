package com.hotel.service;

import com.hotel.entity.Booking;
import com.hotel.entity.Room;
import com.hotel.entity.User;
import com.hotel.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    public void createBooking(User user, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (checkOut.isBefore(checkIn)) {
            throw new IllegalArgumentException("Дата выезда не может быть раньше даты заезда");
        }
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(User user) {
        return bookingRepository.findByUserOrderByCheckInDateDesc(user);
    }

    public Double getAverageDuration() {
        Double avg = bookingRepository.getAverageBookingDuration();
        return avg == null ? 0.0 : avg;
    }

    public Map<String, Double> getBookingsPercentageByType() {
        List<Object[]> counts = bookingRepository.countBookingsByType();
        long totalBookings = bookingRepository.count();
        Map<String, Double> stats = new HashMap<>();

        if (totalBookings == 0) return stats;

        for (Object[] row : counts) {
            String type = (String) row[0];
            Long count = (Long) row[1];
            double percentage = (count.doubleValue() / totalBookings) * 100.0;
            stats.put(type, percentage);
        }
        return stats;
    }
}