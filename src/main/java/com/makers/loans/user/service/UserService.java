package com.makers.loans.user.service;

import org.springframework.stereotype.Service;

import com.makers.loans.user.exception.UserException;
import com.makers.loans.user.model.User;
import com.makers.loans.user.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
            .orElseThrow(() -> new UserException("Usuario no encontrado"));
    }
}
