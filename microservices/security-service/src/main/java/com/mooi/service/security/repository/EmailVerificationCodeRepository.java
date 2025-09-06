package com.mooi.service.security.repository;

import com.mooi.service.security.model.EmailVerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailVerificationCodeRepository extends JpaRepository<EmailVerificationCode, Long> {
    Optional<EmailVerificationCode> findByCodeAndUserIdAndUsedFalse(String code, Long userId);

    Optional<EmailVerificationCode> findTopByUserIdAndUsedFalseOrderByIdDesc(Long userId);
}
