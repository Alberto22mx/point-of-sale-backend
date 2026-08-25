package com.pointofsale.backend.dto.response;

public record SaleResponse(
        int answerCode,
        long movementId,
        long customerId,
        String card,
        String customerName,
        String customerSurname,
        String dateTime,
        double totalMoney,
        double totalMoneyPaid,
        String notes
) {
}
