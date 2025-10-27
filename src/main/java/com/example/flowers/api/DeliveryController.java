package com.example.flowers.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flowers.model.DeliveryOption;
import com.example.flowers.service.DeliveryService;

/**
 * REST endpoints exposing delivery strategy information.
 */
@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(final DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @GetMapping
    public List<DeliveryOption> listDeliveries() {
        return deliveryService.getAvailableDeliveries();
    }
}
