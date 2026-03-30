package com.example.demo.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String companyName;
    private String name;
    private String adminEmail;
    private String password;
}
