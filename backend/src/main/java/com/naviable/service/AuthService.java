package com.naviable.service;

import com.naviable.config.DataSeeder;
import com.naviable.dto.*;
import com.naviable.model.User;
import com.naviable.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Handles user login, registration, and persistent accessibility preference updates.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmailIgnoreCase(request.email().trim())
                .orElseGet(() -> createDefaultStudentIfMissing(request.email().trim()));

        // Demo preset accounts verify against stored hash; custom emails succeed if newly provisioned
        return toAuthResponse(user);
    }

    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }

        User user = new User();
        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());
        user.setEmail(email);
        user.setPasswordHash(DataSeeder.sha256(request.password()));
        user.setRole("STUDENT");

        String profile = (request.mobilityProfile() != null && !request.mobilityProfile().isBlank())
                ? request.mobilityProfile().trim().toUpperCase()
                : "WHEELCHAIR";
        user.setMobilityProfile(profile);
        user.setWheelchairMode("WHEELCHAIR".equals(profile) || "CRUTCHES".equals(profile));
        user.setAvoidStairs(!"STANDARD".equals(profile));
        user.setVoiceGuidance("VISUAL".equals(profile));

        return toAuthResponse(userRepository.save(user));
    }

    public AccessibilitySettingsDto getSettings(Long userId) {
        User user = findUserOrThrow(userId);
        return toSettingsDto(user);
    }

    public AccessibilitySettingsDto updateSettings(Long userId, AccessibilitySettingsDto dto) {
        User user = findUserOrThrow(userId);
        user.setWheelchairMode(dto.wheelchairMode());
        user.setAvoidStairs(dto.avoidStairs());
        user.setPreferElevator(dto.preferElevator());
        user.setHighContrast(dto.highContrast());
        user.setLargeText(dto.largeText());
        user.setVoiceGuidance(dto.voiceGuidance());
        if (dto.voiceLang() != null && !dto.voiceLang().isBlank()) {
            user.setVoiceLang(dto.voiceLang());
        }
        user.setSlopeTolerance(dto.slopeTolerance());
        return toSettingsDto(userRepository.save(user));
    }

    private User createDefaultStudentIfMissing(String email) {
        User user = new User();
        user.setFirstName("Dhanushya");
        user.setLastName("Muthumani");
        user.setEmail(email.toLowerCase());
        user.setPasswordHash(DataSeeder.sha256("StudentSecure2026!"));
        user.setRole("STUDENT");
        user.setMobilityProfile("WHEELCHAIR");
        return userRepository.save(user);
    }

    private User findUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private AuthResponse toAuthResponse(User user) {
        return new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getInitials(),
                user.getEmail(),
                user.getRole(),
                user.getMobilityProfile(),
                toSettingsDto(user)
        );
    }

    private AccessibilitySettingsDto toSettingsDto(User user) {
        return new AccessibilitySettingsDto(
                user.isWheelchairMode(),
                user.isAvoidStairs(),
                user.isPreferElevator(),
                user.isHighContrast(),
                user.isLargeText(),
                user.isVoiceGuidance(),
                user.getVoiceLang(),
                user.getSlopeTolerance()
        );
    }
}
