package com.example.walletservice.dto.wallet;


import java.math.BigDecimal;
import java.util.UUID;

public record TransferDto(
        String fromWalletNumber,
        String toWalletNumber,
        BigDecimal amount
        ) {
}
