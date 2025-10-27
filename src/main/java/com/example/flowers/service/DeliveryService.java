package com.example.flowers.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.flowers.model.DeliveryOption;

/**
 * Provides delivery strategy metadata for API consumers.
 */
@Service
public class DeliveryService {

    public List<DeliveryOption> getAvailableDeliveries() {
        return List.of(
            new DeliveryOption(
                "dhl",
                "DHL Express",
                "Worldwide courier service with end-to-end tracking."
            ),
            new DeliveryOption(
                "post",
                "Postal Service",
                "Cost-effective local and regional postal shipping."
            )
        );
    }
}
