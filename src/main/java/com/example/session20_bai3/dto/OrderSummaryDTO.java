package com.example.session20_bai3.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderSummaryDTO {

    private Double totalSpent;

    private List<String> purchasedItems;
}