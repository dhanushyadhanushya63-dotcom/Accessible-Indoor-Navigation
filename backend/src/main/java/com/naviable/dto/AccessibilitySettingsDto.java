package com.naviable.dto;

public record AccessibilitySettingsDto(
    boolean wheelchairMode,
    boolean avoidStairs,
    boolean preferElevator,
    boolean highContrast,
    boolean largeText,
    boolean voiceGuidance,
    String voiceLang,
    int slopeTolerance
) {}
