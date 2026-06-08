package com.example.session20_bai3.controller;

import com.example.session20_bai3.dto.OrderSummaryDTO;
import com.example.session20_bai3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/my-summary")
    public OrderSummaryDTO summary() {

        return orderService.summary();
    }
}