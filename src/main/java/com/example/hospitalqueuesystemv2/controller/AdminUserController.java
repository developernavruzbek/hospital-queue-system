package com.example.hospitalqueuesystemv2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/admin/user")
public interface AdminUserController {

    @GetMapping("/all-users")
    ResponseEntity<?> getAllUsers();

}
