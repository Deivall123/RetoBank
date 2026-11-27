package com.qvision.parabank.context;

import com.qvision.parabank.data.CustomerData;

public final class SharedCustomerContext {
    private static CustomerData customer;
    private static String initialAccountNumber;
    private static String savingsAccountNumber;

    private SharedCustomerContext() {
    }

    public static synchronized void clear() {
        customer = null;
        initialAccountNumber = null;
        savingsAccountNumber = null;
    }

    public static synchronized void storeCustomer(CustomerData registeredCustomer, String initialAccount) {
        customer = registeredCustomer;
        initialAccountNumber = initialAccount;
        savingsAccountNumber = null;
    }

    public static synchronized CustomerData customer() {
        if (customer == null) {
            throw new IllegalStateException(
                    "No hay un cliente registrado en esta ejecución. Ejecute primero el escenario 1."
            );
        }
        return customer;
    }

    public static synchronized String initialAccountNumber() {
        return initialAccountNumber;
    }

    public static synchronized void storeInitialAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.isBlank()) {
            initialAccountNumber = accountNumber;
        }
    }

    public static synchronized String savingsAccountNumber() {
        return savingsAccountNumber;
    }

    public static synchronized void storeSavingsAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("El número de la cuenta de ahorros no puede estar vacío.");
        }
        savingsAccountNumber = accountNumber;
    }
}
