package com.example.hospitalqueuesystemv2.service.impl;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {
    private final UserRepository userRepository;

    @Override
    public ResponseMessage getAllUsers() {
        List<User> all = userRepository.findAll();
        if (all.isEmpty()) {
            return ResponseMessage
                    .builder().success(false)
                    .message("No users found")
                    .data(null).build();
        }

        return ResponseMessage.builder().success(true).message("All users").data(all).build();
    }


}
