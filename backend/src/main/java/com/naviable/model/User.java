package com.naviable.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Represents a campus user account along with personalized accessibility preferences.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 80)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 80)
    private String lastName;

    @Column(nullable = false, unique = true, length = 160)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(nullable = false, length = 40)
    private String role = "STUDENT";

    @Column(name = "mobility_profile", nullable = false, length = 40)
    private String mobilityProfile = "WHEELCHAIR";

    @Column(name = "wheelchair_mode", nullable = false)
    private boolean wheelchairMode = true;

    @Column(name = "avoid_stairs", nullable = false)
    private boolean avoidStairs = true;

    @Column(name = "prefer_elevator", nullable = false)
    private boolean preferElevator = true;

    @Column(name = "high_contrast", nullable = false)
    private boolean highContrast = false;

    @Column(name = "large_text", nullable = false)
    private boolean largeText = false;

    @Column(name = "voice_guidance", nullable = false)
    private boolean voiceGuidance = false;

    @Column(name = "voice_lang", nullable = false, length = 16)
    private String voiceLang = "both";

    @Column(name = "slope_tolerance", nullable = false)
    private int slopeTolerance = 1;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public User() {}

    public String getFullName() {
        return (firstName + " " + lastName).trim();
    }

    public String getInitials() {
        String f = (firstName != null && !firstName.isEmpty()) ? firstName.substring(0, 1) : "U";
        String l = (lastName != null && !lastName.isEmpty()) ? lastName.substring(0, 1) : "";
        return (f + l).toUpperCase();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getMobilityProfile() { return mobilityProfile; }
    public void setMobilityProfile(String mobilityProfile) { this.mobilityProfile = mobilityProfile; }

    public boolean isWheelchairMode() { return wheelchairMode; }
    public void setWheelchairMode(boolean wheelchairMode) { this.wheelchairMode = wheelchairMode; }

    public boolean isAvoidStairs() { return avoidStairs; }
    public void setAvoidStairs(boolean avoidStairs) { this.avoidStairs = avoidStairs; }

    public boolean isPreferElevator() { return preferElevator; }
    public void setPreferElevator(boolean preferElevator) { this.preferElevator = preferElevator; }

    public boolean isHighContrast() { return highContrast; }
    public void setHighContrast(boolean highContrast) { this.highContrast = highContrast; }

    public boolean isLargeText() { return largeText; }
    public void setLargeText(boolean largeText) { this.largeText = largeText; }

    public boolean isVoiceGuidance() { return voiceGuidance; }
    public void setVoiceGuidance(boolean voiceGuidance) { this.voiceGuidance = voiceGuidance; }

    public String getVoiceLang() { return voiceLang; }
    public void setVoiceLang(String voiceLang) { this.voiceLang = voiceLang; }

    public int getSlopeTolerance() { return slopeTolerance; }
    public void setSlopeTolerance(int slopeTolerance) { this.slopeTolerance = slopeTolerance; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
