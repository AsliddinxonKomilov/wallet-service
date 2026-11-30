package com.example.walletservice.model;

import com.example.walletservice.enums.Currency;
import com.example.walletservice.enums.WalletStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "wallet")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity

public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(nullable = false, unique = true, name = "wallet_number")
    String walletNumber;

    @Column(nullable = false, name = "balance")
    BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "status")
    WalletStatus status = WalletStatus.ACTIVE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "wallet_currency")
    Currency currency = Currency.UZS;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @Column(name = "created_at", nullable = false, updatable = false)
    LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    LocalDateTime updatedAt = LocalDateTime.now();
}