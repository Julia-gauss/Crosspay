package com.julia.crosspay.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.julia.crosspay.dto.LoginRequest;
import com.julia.crosspay.dto.LoginResponse;
import com.julia.crosspay.model.User;
import com.julia.crosspay.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        userRepository.findByEmail(user.getEmail()).ifPresent(existing -> {
            throw new RuntimeException("Já existe um usuário com esse email");
        });

        return userRepository.save(user);
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}