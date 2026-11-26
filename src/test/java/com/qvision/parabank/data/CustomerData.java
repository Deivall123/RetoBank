package com.qvision.parabank.data;

import java.util.UUID;

public record CustomerData(
        String firstName,
        String lastName,
        String street,
        String city,
        String state,
        String zipCode,
        String phone,
        String ssn,
        String username,
        String password
) {
    public static CustomerData unique() {
        String token = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        return new CustomerData(
                "QA",
                "Cliente",
                "100 Automation Street",
                "Testville",
                "CA",
                "90210",
                "5550100100",
                String.format("%09d", Long.parseLong(token.substring(0, 9), 16) % 1_000_000_000L),
                "qa_" + token,
                "QaPass_" + token + "!"
        );
    }
}
