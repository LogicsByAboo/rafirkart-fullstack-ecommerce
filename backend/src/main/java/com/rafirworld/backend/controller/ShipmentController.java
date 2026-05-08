package com.rafirworld.backend.controller;

import com.rafirworld.backend.model.Shipment;
import com.rafirworld.backend.service.ShipmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @PostMapping("/{orderId}")
    public Shipment createShipment(@PathVariable Long orderId){
        return shipmentService.createShipment(orderId);
    }
}