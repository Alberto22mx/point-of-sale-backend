package com.pointofsale.backend.dto.response;

public record CustomerResponse(
        long customerId,
        String card,
        String name,
        String surname,
        String email,
        String identityCard,
        int status,
        double points,
        double credits,
        double giftCredits
) {
}
