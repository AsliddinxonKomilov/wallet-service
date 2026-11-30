package com.example.walletservice.dto.wallet;

import com.example.walletservice.enums.Currency;
import lombok.NonNull;

import java.util.UUID;

public record CreateWallet(
        @NonNull UUID userId,
        @NonNull Currency currency
) {
}