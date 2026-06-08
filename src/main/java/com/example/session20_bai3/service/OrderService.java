package com.example.session20_bai3.service;

import com.example.session20_bai3.dto.OrderSummaryDTO;
import com.example.session20_bai3.entity.PurchaseOrder;
import com.example.session20_bai3.repository.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final PurchaseOrderRepository orderRepository;

    public OrderSummaryDTO summary() {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        List<PurchaseOrder> completedOrders =
                orderRepository.findAll()
                        .stream()
                        .filter(order ->
                                order.getUser()
                                        .getUsername()
                                        .equals(username))
                        .filter(order ->
                                "COMPLETED"
                                        .equals(order.getStatus()))
                        .toList();

        Double totalSpent =
                completedOrders.stream()
                        .flatMap(order ->
                                order.getItems().stream())
                        .mapToDouble(item ->
                                item.getQuantity()
                                        * item.getUnitPrice())
                        .sum();

        List<String> products =
                completedOrders.stream()
                        .flatMap(order ->
                                order.getItems().stream())
                        .map(item ->
                                item.getProduct().getName())
                        .distinct()
                        .toList();

        return OrderSummaryDTO.builder()
                .totalSpent(totalSpent)
                .purchasedItems(products)
                .build();
    }
}