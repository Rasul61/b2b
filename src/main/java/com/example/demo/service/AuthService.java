package com.example.demo.service;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.AdminUser;
import com.example.demo.entity.Company;
import com.example.demo.entity.Role;
import com.example.demo.repository.AdminUserRepository;
import com.example.demo.repository.CompanyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final CompanyRepository companyRepo;
    private final AdminUserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final VerificationService verificationService;
    private final RedisTemplate<String, Object> redisTemplate;

    @Transactional
    public void registerCompany(RegisterRequest dto) {
        Company company = new Company();
        company.setName(dto.getCompanyName());
        company.setEmail(dto.getAdminEmail());
        company.setVerified(false);
        company = companyRepo.save(company);

        AdminUser superAdmin = new AdminUser();
        superAdmin.setEmail(dto.getAdminEmail());
        superAdmin.setPassword(passwordEncoder.encode(dto.getPassword()));
        superAdmin.setRole(Role.SUPER_ADMIN);
        superAdmin.setCompany(company);
        superAdmin.setEmailVerified(false);

        userRepo.save(superAdmin);
        sendVerification(superAdmin.getEmail());
    }

    @Transactional
    public void createAdmin(AdminUser newAdminData, AdminUser currentUser) {
        if (currentUser.getRole() != Role.SUPER_ADMIN) {
            throw new RuntimeException("Access Denied: Only SUPER_ADMIN can create admins");
        }

        if (userRepo.existsByEmail(newAdminData.getEmail())) {
            throw new RuntimeException("User with this email already exists");
        }

        newAdminData.setRole(Role.ADMIN);
        newAdminData.setPassword(passwordEncoder.encode(newAdminData.getPassword()));
        newAdminData.setCompany(currentUser.getCompany());
        newAdminData.setEmailVerified(false);

        userRepo.save(newAdminData);
        sendVerification(newAdminData.getEmail());
    }

    public AuthResponse login(String email, String password) {
        AdminUser user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.isEmailVerified()) {
            throw new RuntimeException("Please verify your email first");
        }

        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        redisTemplate.opsForValue().set(
                "REFRESH_TOKEN:" + email,
                refreshToken,
                7, TimeUnit.DAYS
        );

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    private void sendVerification(String email) {
        String code = String.format("%06d", new Random().nextInt(1000000));
        verificationService.saveVerificationCode(email, code);
        System.out.println("DEBUG: Verification code for " + email + " is " + code);
    }
}