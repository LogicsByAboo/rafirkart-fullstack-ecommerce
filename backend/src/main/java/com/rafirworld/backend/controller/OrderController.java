package com.rafirworld.backend.controller;

import com.rafirworld.backend.dto.order.OrderRequestDTO;
import com.rafirworld.backend.dto.order.OrderResponseDTO;
import com.rafirworld.backend.service.OrderService;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // CREATE ORDER
    @PostMapping
    public OrderResponseDTO createOrder(
            @RequestBody OrderRequestDTO request
    ) {
        return orderService.createOrder(request);
    }

    // GET ALL ORDERS
    @GetMapping
    public Page<OrderResponseDTO> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return orderService.getAllOrders(page, size, sortBy);
    }

    // GET ORDER BY ID
    @GetMapping("/{id}")
    public OrderResponseDTO getOrderById(
            @PathVariable Long id
    ) {
        return orderService.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable Long id){
    return orderService.cancelOrder(id);
}
}