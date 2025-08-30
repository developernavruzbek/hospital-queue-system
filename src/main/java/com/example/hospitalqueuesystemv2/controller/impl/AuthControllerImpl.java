package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.AuthController;
import com.example.hospitalqueuesystemv2.dto.UserAddDTO;
import com.example.hospitalqueuesystemv2.dto.UserEmailAndPassword;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {
    private  final AuthService authService;
    @Override
    public ResponseEntity<?> signup(UserAddDTO userAddDTO) {
        ResponseMessage signup = authService.signup(userAddDTO);
        return ResponseEntity.status(signup.getSuccess()?200:400).body(signup);
    }

    @Override
    public ResponseEntity<?> signin(UserEmailAndPassword userEmailAndPassword) {
        ResponseMessage signin = authService.signin(userEmailAndPassword);
        return ResponseEntity.status(signin.getSuccess()?200:400).body(signin);
    }

    @Override
    public ResponseEntity<?> confirm(String code, String email) {
        ResponseMessage confirm = authService.confirm(code, email);
        return ResponseEntity.status(confirm.getSuccess()?200:400).body(confirm);
    }
}
