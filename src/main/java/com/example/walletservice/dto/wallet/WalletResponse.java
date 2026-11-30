package com.example.walletservice.dto.wallet;

import com.example.walletservice.enums.Currency;
import com.example.walletservice.enums.WalletStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WalletResponse(
        UUID id,
        String walletNumber,
        Currency currency,
        BigDecimal balance,
        WalletStatus status,
        LocalDateTime createdAt
) {}