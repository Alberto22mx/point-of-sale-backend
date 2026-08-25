package com.pointofsale.backend.dto.request;

public record SaleRequest(
        String sessionId,
        long customerId,
        double totalMoney,
        String notes
) {
}
