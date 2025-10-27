package com.example.flowers.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flowers.model.PaymentOption;
import com.example.flowers.service.PaymentService;

/**
 * REST endpoints exposing payment strategy information.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(final PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<PaymentOption> listPayments() {
        return paymentService.getAvailablePayments();
    }
}
