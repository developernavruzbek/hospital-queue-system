package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface AdminUserService {

    ResponseMessage getAllUsers();

}
