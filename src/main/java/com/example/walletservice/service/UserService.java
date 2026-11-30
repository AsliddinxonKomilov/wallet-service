package com.example.walletservice.service;

import com.example.walletservice.dto.user.CreateUserRequest;
import com.example.walletservice.model.User;
import com.example.walletservice.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Transactional(readOnly = true)
public class UserService {

    UserRepository userRepository;

    @Transactional
    public UUID create(CreateUserRequest userRequest) {
        User user = new User();
        user.setFullName(userRequest.fullName());
        user.setEmail(userRequest.email());
        user.setPassword(userRequest.password());
        return userRepository.save(user).getId();
    }

}
