package com.hotel.controller;

import com.hotel.entity.Room;
import com.hotel.entity.User;
import com.hotel.service.BookingService;
import com.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class BookingController {
    @Autowired
    private BookingService bookingService;
    @Autowired
    private RoomService roomService;

    @PostMapping("/book")
    public String bookRoom(@RequestParam Long roomId,
                           @RequestParam String checkIn,
                           @RequestParam String checkOut,
                           @AuthenticationPrincipal User user,
                           Model model) {
        try {
            Room room = roomService.getRoomById(roomId);
            LocalDate in = LocalDate.parse(checkIn);
            LocalDate out = LocalDate.parse(checkOut);
            bookingService.createBooking(user, room, in, out);
            return "redirect:/my-bookings";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при бронировании");
            return "error";
        }
    }

    @GetMapping("/my-bookings")
    public String myBookings(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("bookings", bookingService.getUserBookings(user));
        return "my-bookings";
    }
}