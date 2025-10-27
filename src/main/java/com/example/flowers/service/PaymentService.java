package com.example.flowers.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.flowers.model.PaymentOption;

/**
 * Provides payment strategy metadata for API consumers.
 */
@Service
public class PaymentService {

    public List<PaymentOption> getAvailablePayments() {
        return List.of(
            new PaymentOption(
                "paypal",
                "PayPal",
                "Secure checkout using a linked PayPal account."
            ),
            new PaymentOption(
                "credit-card",
                "Credit Card",
                "Pay with major credit cards using encrypted processing."
            )
        );
    }
}
