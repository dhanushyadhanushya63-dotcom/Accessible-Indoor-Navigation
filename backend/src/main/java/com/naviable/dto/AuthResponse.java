package com.naviable.dto;

public record AuthResponse(
    Long id,
    String name,
    String initials,
    String email,
    String role,
    String mobilityProfile,
    AccessibilitySettingsDto settings
) {}
