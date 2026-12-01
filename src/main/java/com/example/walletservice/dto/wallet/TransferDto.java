package com.example.walletservice.dto.wallet;


import java.math.BigDecimal;


public record TransferDto(
        String fromWalletNumber,
        String toWalletNumber,
        BigDecimal amount
        ) {
}
