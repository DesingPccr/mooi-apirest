package com.mooi.service.security.service;

import com.mooi.service.security.model.EmailVerificationCode;
import com.mooi.service.security.model.User;
import com.mooi.service.security.repository.EmailVerificationCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailVerificationService {

    private final EmailVerificationCodeRepository codeRepository;

    public EmailVerificationCode createVerificationCode(User user) {
        String code = UUID.randomUUID().toString().replace("-", "").substring(0, 6); // 6 caracteres aleatorios
        EmailVerificationCode verificationCode = EmailVerificationCode.builder()
                .user(user)
                .code(code)
                .expiresAt(Instant.now().plus(10, ChronoUnit.MINUTES))
                .used(false)
                .build();
        return codeRepository.save(verificationCode);
    }

    public boolean verifyCode(User user, String code) {
        return codeRepository.findByCodeAndUserIdAndUsedFalse(code, user.getId())
                .filter(c -> c.getExpiresAt().isAfter(Instant.now()))
                .map(c -> {
                    c.setUsed(true);
                    codeRepository.save(c);
                    return true;
                }).orElse(false);
    }
}
