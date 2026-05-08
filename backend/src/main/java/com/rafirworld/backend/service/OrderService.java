package com.rafirworld.backend.service;

import com.rafirworld.backend.dto.order.OrderRequestDTO;
import com.rafirworld.backend.dto.order.OrderResponseDTO;
import com.rafirworld.backend.exception.ResourceNotFoundException;
import com.rafirworld.backend.model.Order;
import com.rafirworld.backend.model.Product;
import com.rafirworld.backend.repository.OrderRepository;
import com.rafirworld.backend.repository.ProductRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    // CREATE ORDER
    public OrderResponseDTO createOrder(OrderRequestDTO request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + request.getProductId()));

        // STOCK CHECK
        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock available");
        }

        double totalAmount = product.getPrice() * request.getQuantity();

        double advanceAmount;
        double remainingAmount;

        if ("COD".equalsIgnoreCase(request.getPaymentType())) {
            advanceAmount = totalAmount * 0.15;
            remainingAmount = totalAmount - advanceAmount;
        } else {
            advanceAmount = totalAmount;
            remainingAmount = 0;
        }

        Order order = new Order();
        order.setProductId(product.getId());
        order.setQuantity(request.getQuantity());
        order.setTotalAmount(totalAmount);
        order.setAdvanceAmount(advanceAmount);
        order.setRemainingAmount(remainingAmount);
        order.setPaymentType(request.getPaymentType());

        Order savedOrder = orderRepository.save(order);

        // REDUCE STOCK
        product.setStock(product.getStock() - request.getQuantity());
        productRepository.save(product);

        return new OrderResponseDTO(
                savedOrder.getId(),
                savedOrder.getProductId(),
                savedOrder.getQuantity(),
                savedOrder.getTotalAmount(),
                savedOrder.getAdvanceAmount(),
                savedOrder.getRemainingAmount(),
                savedOrder.getPaymentType(),
                savedOrder.getOrderDate()
        );
    }

    // GET ALL ORDERS
    public Page<OrderResponseDTO> getAllOrders(int page, int size, String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy).descending());

        Page<Order> orders = orderRepository.findAll(pageable);

        return orders.map(order -> new OrderResponseDTO(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotalAmount(),
                order.getAdvanceAmount(),
                order.getRemainingAmount(),
                order.getPaymentType(),
                order.getOrderDate()
        ));
    }

    // GET ORDER BY ID
    public OrderResponseDTO getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id: " + id));

        return new OrderResponseDTO(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotalAmount(),
                order.getAdvanceAmount(),
                order.getRemainingAmount(),
                order.getPaymentType(),
                order.getOrderDate()
        );
    }

    // CANCEL ORDER + RESTORE STOCK
    public String cancelOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id: " + id));

        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + order.getProductId()));

        // RESTORE STOCK
        product.setStock(product.getStock() + order.getQuantity());
        productRepository.save(product);

        orderRepository.delete(order);

        return "Order cancelled successfully and stock restored";
    }
}