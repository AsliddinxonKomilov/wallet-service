package com.example.walletservice.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDto(
        @NotBlank String fullName,
        @NotBlank @Email String email,
        @NotBlank String password
) {}