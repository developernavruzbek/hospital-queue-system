package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.AdminUserController;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AdminUserControllerImpl implements AdminUserController {
    private final AdminUserService adminUserService;
    @Override
    public ResponseEntity<?> getAllUsers() {
        ResponseMessage allUsers = adminUserService.getAllUsers();
        return ResponseEntity.status(allUsers.getSuccess()?200:400).body(allUsers);
    }

}
