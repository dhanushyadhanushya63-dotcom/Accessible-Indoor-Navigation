package com.naviable.controller;

import com.naviable.dto.AccessibilitySettingsDto;
import com.naviable.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/settings")
public class UserSettingsController {

    private final AuthService authService;

    public UserSettingsController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping
    public ResponseEntity<AccessibilitySettingsDto> getSettings(@PathVariable Long userId) {
        return ResponseEntity.ok(authService.getSettings(userId));
    }

    @PutMapping
    public ResponseEntity<AccessibilitySettingsDto> updateSettings(@PathVariable Long userId,
                                                                   @RequestBody AccessibilitySettingsDto dto) {
        return ResponseEntity.ok(authService.updateSettings(userId, dto));
    }
}
