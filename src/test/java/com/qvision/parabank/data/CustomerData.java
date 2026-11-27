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
    public static CustomerData fromEnvironment() {
        String token = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        String configuredUsername = System.getenv("PARABANK_USERNAME");
        String configuredPassword = System.getenv("PARABANK_PASSWORD");
        boolean hasUsername = configuredUsername != null && !configuredUsername.isBlank();
        boolean hasPassword = configuredPassword != null && !configuredPassword.isBlank();
        if (!hasUsername || !hasPassword) {
            throw new IllegalStateException(
                    "Configure PARABANK_USERNAME y PARABANK_PASSWORD en la ejecución de IntelliJ."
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
                configuredUsername.trim(),
                configuredPassword
        );
    }

    @Override
    public String toString() {
        return "CustomerData[username=" + username + ", password=[REDACTED]]";
    }
}
