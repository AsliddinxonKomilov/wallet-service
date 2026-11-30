package com.example.walletservice.dto.user;

import com.example.walletservice.enums.UserStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDto (
        UUID id,
        String fullName,
        String email,
        UserStatus status,
        LocalDateTime createdAt
) {
}
