package com.example.demo.controller;

import com.example.demo.entity.AdminUser;
import com.example.demo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AuthService authService;

    @PostMapping
    public ResponseEntity<String> createAdmin(
            @RequestBody AdminUser newAdmin,
            @AuthenticationPrincipal AdminUser currentUser) {
        authService.createAdmin(newAdmin, currentUser);
        return ResponseEntity.ok("Admin created!");
    }
}