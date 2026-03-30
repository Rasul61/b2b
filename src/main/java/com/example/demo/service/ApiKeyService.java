package com.example.demo.service;

import com.example.demo.dto.ApiKeyDto;
import com.example.demo.entity.ApiKey;
import com.example.demo.repository.ApiKeyRepository;
import com.example.demo.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyService {

    private final ApiKeyRepository keyRepo;
    private final PasswordEncoder passwordEncoder;
    private final CompanyRepository companyRepo;

    public String generateKeyForCompany(Long companyId, String keyName) {
        String rawKey = "sk_live_" + UUID.randomUUID().toString().replace("-", "");

        ApiKey apiKey = new ApiKey();
        apiKey.setName(keyName);
        apiKey.setKeyPrefix(rawKey.substring(0, 8));
        apiKey.setHashedKey(passwordEncoder.encode(rawKey));


        apiKey.setCompany(companyRepo.getReferenceById(companyId));

        keyRepo.save(apiKey);
        return rawKey;
    }

}

