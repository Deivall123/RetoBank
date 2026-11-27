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
    public static CustomerData uniqueOrConfigured() {
        String token = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        String configuredUsername = System.getenv("PARABANK_USERNAME");
        String configuredPassword = System.getenv("PARABANK_PASSWORD");
        boolean hasUsername = configuredUsername != null && !configuredUsername.isBlank();
        boolean hasPassword = configuredPassword != null && !configuredPassword.isBlank();
        if (hasUsername != hasPassword) {
            throw new IllegalStateException(
                    "Configure ambas variables PARABANK_USERNAME y PARABANK_PASSWORD, o ninguna."
            );
        }

        return new CustomerData(
                "QA",
                "Cliente",
                "100 Automation Street",
                "Testville",
                "CA",
                "90210",
                "5550100100",
                String.format("%09d", Long.parseLong(token.substring(0, 9), 16) % 1_000_000_000L),
                hasUsername ? configuredUsername.trim() : "qa_" + token,
                hasPassword ? configuredPassword : "QaPass_" + token + "!"
        );
    }

    @Override
    public String toString() {
        return "CustomerData[username=" + username + ", password=[REDACTED]]";
    }
}
