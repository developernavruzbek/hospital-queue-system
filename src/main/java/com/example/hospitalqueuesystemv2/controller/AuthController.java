package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.UserAddDTO;
import com.example.hospitalqueuesystemv2.dto.UserEmailAndPassword;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
public interface AuthController {
    @PostMapping("/signup")
    ResponseEntity<?> signup(@RequestBody UserAddDTO userAddDTO);

    @PostMapping("/signin")
    ResponseEntity<?> signin(@RequestBody UserEmailAndPassword userEmailAndPassword);

    @GetMapping("/confirm")
    ResponseEntity<?> confirm(@RequestParam String code, @RequestParam String email);

}
