package com.example.booking.service;

import com.example.booking.model.Payment;
import com.example.booking.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    public Payment processPayment(Payment payment) {
        // Logic to process payment
        // Save payment details to the database
        return payment;
    }

    public Payment getPaymentDetails(Long paymentId) {
        // Logic to retrieve payment details by paymentId
        return new Payment(); // Placeholder for actual implementation
    }
}