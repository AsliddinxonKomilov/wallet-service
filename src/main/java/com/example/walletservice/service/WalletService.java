package com.example.walletservice.service;


import com.example.walletservice.dto.wallet.CreateWallet;
import com.example.walletservice.dto.wallet.TransferDto;
import com.example.walletservice.dto.wallet.WalletResponse;
import com.example.walletservice.enums.WalletStatus;
import com.example.walletservice.model.User;
import com.example.walletservice.model.Wallet;
import com.example.walletservice.repository.UserRepository;
import com.example.walletservice.repository.WalletRepository;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.UUID;


@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Transactional(readOnly = true)
public class WalletService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransferDto walletDeposit;

    public WalletService(UserRepository userRepository, WalletRepository walletRepository, TransferDto walletDeposit) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.walletDeposit = walletDeposit;
    }

    @Transactional
    public WalletResponse create(CreateWallet request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.userId()));

        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setWalletNumber(generateNumber());
        wallet.setCurrency(request.currency());
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setStatus(WalletStatus.ACTIVE);

        Wallet saved = walletRepository.save(wallet);

        return new WalletResponse(
                saved.getId(),
                saved.getWalletNumber(),
                saved.getCurrency(),
                saved.getBalance(),
                saved.getStatus(),
                saved.getCreatedAt()
        );
    }

    public List<WalletResponse> getByUserId(UUID userId) {
        return walletRepository.findAllByUserId(userId)
                .stream()
                .map(wallet -> new WalletResponse(
                        wallet.getId(),
                        wallet.getWalletNumber(),
                        wallet.getCurrency(),
                        wallet.getBalance(),
                        wallet.getStatus(),
                        wallet.getCreatedAt()
                ))
                .toList();
    }

    private String generateNumber() {
        List<String> list = List.of("9860", "8600", "5614");
        Random random = new Random();

        String prefix = list.get(random.nextInt(list.size()));
        StringBuilder sb = new StringBuilder(prefix);

        for (int i = 0; i < 12; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public TransferDto transferAmount(TransferDto transferDto) {
        if ()
    }
}