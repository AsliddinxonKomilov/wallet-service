package com.example.walletservice.model;

import com.example.walletservice.enums.Role;
import com.example.walletservice.enums.UserStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(nullable = false, name = "full_name")
    String fullName;

    @Column(nullable = false, unique = true, name = "username")
    String username;

    @Column(nullable = false, unique = true, name = "email")
    String email;

    @Column(nullable = false, name = "password")
    String password;

    @Column
    Role role = Role.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "status")
    UserStatus status = UserStatus.PENDING;

    @Column(nullable = false, name = "created_at")
    LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    List<Wallet> wallets = new ArrayList<>();
}
