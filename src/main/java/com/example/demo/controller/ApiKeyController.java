package com.example.demo.controller;

import com.example.demo.dto.ApiKeyDto;
import com.example.demo.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/api-keys")
@RequiredArgsConstructor
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    @PostMapping("/generate")
    public ApiKeyDto generate(@RequestParam String name) {
        Long companyId = 3L;

        String key = apiKeyService.generateKeyForCompany(companyId, name);

        ApiKeyDto response = ApiKeyDto.builder()
                .apiKey(key)
                .build();

        return ResponseEntity.ok(response).getBody();
    }
}
