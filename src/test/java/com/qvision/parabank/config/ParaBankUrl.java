package com.qvision.parabank.config;

public final class ParaBankUrl {
    private static final String DEFAULT_URL = "https://parabank.parasoft.com/parabank";

    private ParaBankUrl() {
    }

    public static String base() {
        String configured = System.getenv("PARABANK_BASE_URL");
        if (configured == null || configured.isBlank()) {
            configured = System.getProperty("parabank.base.url");
        }
        String baseUrl = configured == null || configured.isBlank() ? DEFAULT_URL : configured;
        return baseUrl.replaceAll("/+$", "");
    }

    public static String page(String page) {
        return base() + "/" + page;
    }
}
