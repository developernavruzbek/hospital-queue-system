package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.UserAddDTO;
import com.example.hospitalqueuesystemv2.dto.UserEmailAndPassword;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public interface AuthService {

    ResponseMessage signup( UserAddDTO userAddDTO);

    ResponseMessage signin( UserEmailAndPassword userEmailAndPassword);

    ResponseMessage confirm(String code, String email);
}
