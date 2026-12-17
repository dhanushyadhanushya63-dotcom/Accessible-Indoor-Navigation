package com.naviable.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Records completed or rerouted indoor navigation journeys for user history tracking.
 */
@Entity
@Table(name = "navigation_history")
public class NavigationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "from_node", nullable = false, length = 120)
    private String from;

    @Column(name = "to_node", nullable = false, length = 120)
    private String to;

    @Column(name = "travel_mode", nullable = false, length = 80)
    private String mode;

    @Column(name = "distance_meters", nullable = false)
    private int distanceMeters;

    @Column(name = "estimated_time", nullable = false, length = 40)
    private String time;

    @Column(name = "journey_date", nullable = false, length = 80)
    private String date;

    @Column(nullable = false, length = 80)
    private String status = "Completed";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public NavigationHistory() {}

    public NavigationHistory(Long userId, String from, String to, String mode,
                             int distanceMeters, String time, String date, String status) {
        this.userId = userId;
        this.from = from;
        this.to = to;
        this.mode = mode;
        this.distanceMeters = distanceMeters;
        this.time = time;
        this.date = date;
        this.status = status;
    }

    public String getDistance() {
        return distanceMeters + "m";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public int getDistanceMeters() { return distanceMeters; }
    public void setDistanceMeters(int distanceMeters) { this.distanceMeters = distanceMeters; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
