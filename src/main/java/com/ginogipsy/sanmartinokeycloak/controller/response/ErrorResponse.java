package com.ginogipsy.sanmartinokeycloak.controller.response;

public record ErrorResponse(
        int status,
        String message,
        long timestamp
) {}