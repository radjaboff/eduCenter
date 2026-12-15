package com.educenter.user.service;

import com.educenter.common.exception.exceptions.UserNotFoundException;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserByUsername(String username) {

        Optional<User> optional = userRepository.findByUsername(username);

        return optional.orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public User getUserById(Integer userId) {

        Optional<User> optional = userRepository.findById(userId);

        return optional.orElseThrow(() -> new UserNotFoundException("User not found"));
    }


}
