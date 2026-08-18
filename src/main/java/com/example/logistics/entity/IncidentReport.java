package com.example.logistics.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * IncidentReport represents the verified and persistent domain model in the database.
 * It enforces JPA constraints (default constructor, auto-generated ID, column constraints)
 * and keeps business rules secure by validating inputs and encapsulating state.
 */
@Entity
@Table(name = "incident_reports")
public class IncidentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Severity severity;

    @Column(name = "driver_name")
    private String driverName;

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "extracted_timestamp")
    private String extractedTimestamp;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public enum Severity {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    // Required by JPA Spec (protected to prevent arbitrary empty creation)
    protected IncidentReport() {
    }

    // Constructor for creating new reports from validated extraction DTO
    public IncidentReport(String title, String location, Severity severity, String driverName, String vehicleNumber, String description, String extractedTimestamp) {
        validateInputs(title, location, severity, description);
        this.title = title.trim();
        this.location = location.trim();
        this.severity = severity;
        this.driverName = driverName != null ? driverName.trim() : null;
        this.vehicleNumber = vehicleNumber != null ? vehicleNumber.trim() : null;
        this.description = description.trim();
        this.extractedTimestamp = extractedTimestamp != null ? extractedTimestamp.trim() : null;
        this.createdAt = LocalDateTime.now();
    }

    // Defensive input validation at construction level
    private void validateInputs(String title, String location, Severity severity, String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be null or blank");
        }
        if (severity == null) {
            throw new IllegalArgumentException("Severity cannot be null");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank");
        }
    }

    // Custom business method instead of open setters to allow updates defensively
    public void updateSeverity(Severity newSeverity) {
        if (newSeverity == null) {
            throw new IllegalArgumentException("New severity cannot be null");
        }
        this.severity = newSeverity;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public Severity getSeverity() {
        return severity;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getDescription() {
        return description;
    }

    public String getExtractedTimestamp() {
        return extractedTimestamp;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
