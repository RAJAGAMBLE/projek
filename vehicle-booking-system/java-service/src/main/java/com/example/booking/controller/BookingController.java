package com.example.booking.controller;

import com.example.booking.model.Order;
import com.example.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Order createBooking(@RequestBody Order order) {
        return bookingService.createBooking(order);
    }

    @GetMapping("/{customerId}")
    public List<Order> getBookingsByCustomer(@PathVariable Long customerId) {
        return bookingService.getBookingsByCustomer(customerId);
    }

    @DeleteMapping("/{orderId}")
    public void cancelBooking(@PathVariable Long orderId) {
        bookingService.cancelBooking(orderId);
    }
}