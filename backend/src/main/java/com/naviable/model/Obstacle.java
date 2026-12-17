package com.naviable.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Represents a live corridor obstacle or maintenance hazard affecting routing.
 */
@Entity
@Table(name = "obstacles")
public class Obstacle {

    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false, length = 160)
    private String location;

    @Column(name = "corridor_id", nullable = false, length = 64)
    private String corridorId;

    @Column(name = "obstacle_type", nullable = false, length = 120)
    private String type;

    @Column(nullable = false, length = 20)
    private String severity = "medium";

    @Column(nullable = false)
    private boolean blocked = true;

    @Column(name = "reported_at", nullable = false, length = 80)
    private String reportedAt = "Just now";

    @Column(length = 500)
    private String details;

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    public Obstacle() {}

    public Obstacle(String id, String location, String corridorId, String type,
                    String severity, boolean blocked, String reportedAt, String details) {
        this.id = id;
        this.location = location;
        this.corridorId = corridorId;
        this.type = type;
        this.severity = severity;
        this.blocked = blocked;
        this.reportedAt = reportedAt;
        this.details = details;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCorridorId() { return corridorId; }
    public void setCorridorId(String corridorId) { this.corridorId = corridorId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public String getReportedAt() { return reportedAt; }
    public void setReportedAt(String reportedAt) { this.reportedAt = reportedAt; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
