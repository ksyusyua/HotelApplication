package com.hotel.controller;

import com.hotel.service.BookingService;
import com.hotel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        model.addAttribute("userCount", userService.getTotalUsers());
        model.addAttribute("avgDuration", String.format("%.1f", bookingService.getAverageDuration()));
        model.addAttribute("roomStats", bookingService.getBookingsPercentageByType());
        return "statistics";
    }
}