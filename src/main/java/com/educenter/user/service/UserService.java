package com.educenter.user.service;

import com.educenter.auth.entity.AuthUser;
import com.educenter.common.exception.exceptions.UserNotFoundException;
import com.educenter.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthUser getUserByUsername(String username) {

        Optional<AuthUser> optional = userRepository.findByUsername(username);

        return optional.orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public AuthUser getUserById(Integer userId) {

        Optional<AuthUser> optional = userRepository.findById(userId);

        return optional.orElseThrow(() -> new UserNotFoundException("User not found"));
    }


}
