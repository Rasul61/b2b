package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class VerificationService {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String PREFIX = "VERIFY_";

    //15 minut xranim
    public void saveVerificationCode(String email, String code) {
        redisTemplate.opsForValue().set(PREFIX + email, code, 15, TimeUnit.MINUTES);
    }
}
