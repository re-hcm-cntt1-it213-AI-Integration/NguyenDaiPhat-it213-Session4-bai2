package com.example.logistics.dto;

import java.util.Objects;

/**
 * IncidentExtraction represents the raw structured data extracted from the LLM model.
 * It is immutable, enforces basic validation at creation, and acts as a defensive shield
 * before mapping to the persistence layer.
 */
public record IncidentExtraction(
    String title,
    String location,
    String severity,
    String driverName,
    String vehicleNumber,
    String description,
    String timestampStr
) {
    // Compact constructor for defensive validation
    public IncidentExtraction {
        Objects.requireNonNull(title, "Title cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        Objects.requireNonNull(severity, "Severity cannot be null");
        Objects.requireNonNull(description, "Description cannot be null");
        
        if (title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        if (location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be blank");
        }
        if (severity.isBlank()) {
            throw new IllegalArgumentException("Severity cannot be blank");
        }
        
        // Normalize severity to uppercase
        severity = severity.trim().toUpperCase();
        if (!severity.equals("LOW") && !severity.equals("MEDIUM") && !severity.equals("HIGH") && !severity.equals("CRITICAL")) {
            throw new IllegalArgumentException("Invalid severity level: " + severity);
        }
    }
}
