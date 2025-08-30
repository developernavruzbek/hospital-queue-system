package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.UserAddDTO;
import com.example.hospitalqueuesystemv2.dto.UserEmailAndPassword;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.Role;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.AuthService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JavaMailSender javaMailSender;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    @Override
    public ResponseMessage signup(UserAddDTO userAddDTO) {
        if (userRepository.existsByEmail(userAddDTO.getEmail())) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("User already exists")
                    .data(userAddDTO.getFullName()).build();
        }

        User user = new User();
        user.setFullName(userAddDTO.getFullName());
        user.setEmail(userAddDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userAddDTO.getPassword()));
        user.setRole(Role.USER);
        String code = generateCode();
        user.setConfCode(code);
        user.setEnabled(false);

        userRepository.save(user);
        sendVerificationCode(userAddDTO.getEmail(), code);

        return ResponseMessage.builder().success(true).message("Sign up done...").data(userAddDTO).build();
    }

    public void sendVerificationCode(String toEmail, String code) {

        String subject = "Tasdiqlash kodingiz";
        String body = "Hurmatli foydalanuvchi,\n\nSizning tasdiqlash kodingiz: " + code + "\n\nIltimos, bu kodni hech kimga bermang. Yoki quyidagi link orqali tasdiqlang:\n" +
                "http://localhost:8080/auth/confirm?code=" + code + "&email=" + toEmail + "\n\n" +
                "Hurmat bilan,\n" +
                "Sizning tizimingiz";
        System.out.println(body);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("husanchoriyev20040406@gmail.com"); // o'z emailingiz
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        javaMailSender.send(message);
    }


    private String generateCode() {

        StringBuilder  stringBuilder = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            stringBuilder.append(random.nextInt(9));
        }
        return stringBuilder.toString();
    }

    @Override
    public ResponseMessage signin(UserEmailAndPassword userEmailAndPassword) {

        Optional<User> user = userRepository.findByEmail(userEmailAndPassword.getEmail());

        if(user.isEmpty()){
            return ResponseMessage.builder().success(false).message("User not found").data(userEmailAndPassword).build();
        }

        if (passwordEncoder.matches(userEmailAndPassword.getPassword(), user.get().getPassword())) {
            if(!user.get().getEnabled()){
                return  ResponseMessage.builder().success(false)
                        .message("Please confirm your email")
                        .data(userEmailAndPassword).build();
            }

            String token =  jwtService.generateToken(user.get().getUsername());
            return ResponseMessage.builder()
                    .success(true).message("Sign in successful")
                    .data(token).build();
        }

        return ResponseMessage.builder().success(false).message("Invalid password").data(userEmailAndPassword).build();
    }

    @Override
    public ResponseMessage confirm(String code, String email) {
        Optional<User> user = userRepository.findByEmail(email);
        if(user.isEmpty()){
            return ResponseMessage.builder().success(false).message("User not found").data(email).build();
        }
        boolean b = userRepository.existsByEmailAndConfCode(email, code);
        if(b){
            if (user.get().getEnabled()){
                return  ResponseMessage.builder()
                        .success(false)
                        .message("Email is already confirmed")
                        .data(email).build();
            }

            user.get().setEnabled(true);
            userRepository.save(user.get());
            return ResponseMessage.builder()
                    .success(true).message("Email confirmed successfully")
                    .data(email).build();
        }
        return ResponseMessage.builder()
                .success(false)
                .message("CONFIRMATION CODE OR EMAIL IS INCORRECT")
                .data(email+"  \n " + code)
                .build();
    }
}
