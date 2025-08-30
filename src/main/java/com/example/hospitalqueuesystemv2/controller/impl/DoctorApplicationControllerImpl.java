package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.DoctorApplicationController;
import com.example.hospitalqueuesystemv2.dto.DoctorApplicationAddDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.DoctorApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DoctorApplicationControllerImpl implements DoctorApplicationController {
   private final DoctorApplicationService doctorApplicationService;

    @Override
    public ResponseEntity<?> getApplications() {
        ResponseMessage responseMessage = doctorApplicationService.getApplications();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> applyDoctor(DoctorApplicationAddDTO doctorApplicationAddDTO) {
        ResponseMessage responseMessage = doctorApplicationService.applyDoctor(doctorApplicationAddDTO);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getMyDoctorApply() {
        ResponseMessage responseMessage = doctorApplicationService.getMyDoctorApply();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> approvedApplication(Long applicationId) {
        ResponseMessage responseMessage = doctorApplicationService.approvedApplication(applicationId);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> rejectedApplication(Long applicationId) {
        ResponseMessage responseMessage = doctorApplicationService.rejectedApplication(applicationId);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
