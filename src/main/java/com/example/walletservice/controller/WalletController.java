package com.example.walletservice.controller;

import com.example.walletservice.dto.wallet.CreateWallet;
import com.example.walletservice.dto.wallet.TransferDto;
import com.example.walletservice.dto.wallet.WalletResponse;
import com.example.walletservice.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/wallets")

public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallets")
    public ResponseEntity<WalletResponse> create(@RequestBody CreateWallet request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(walletService.create(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WalletResponse>> getByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(walletService.getByUserId(userId));
    }

    @PostMapping("/transfer")
    public ResponseEntity<WalletResponse> transfer(@RequestBody TransferDto request) {
        WalletResponse response = walletService.transfer(request);
        return ResponseEntity.ok(response);

    }
}
