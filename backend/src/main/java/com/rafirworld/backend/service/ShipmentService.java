package com.rafirworld.backend.service;

import com.rafirworld.backend.model.Shipment;
import com.rafirworld.backend.repository.ShipmentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public Shipment createShipment(Long orderId) {

        Shipment shipment = new Shipment();

        shipment.setOrderId(orderId);
        shipment.setCourierName("Delhivery");
        shipment.setTrackingId("DLV-" + UUID.randomUUID().toString().substring(0,8));
        shipment.setShipmentStatus("CREATED");

        return shipmentRepository.save(shipment);
    }
}