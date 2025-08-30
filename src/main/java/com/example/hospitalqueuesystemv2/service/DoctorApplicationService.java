package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.DoctorApplicationAddDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.stereotype.Service;

@Service
public interface DoctorApplicationService {

    ResponseMessage applyDoctor(DoctorApplicationAddDTO doctorApplicationAddDTO);

    ResponseMessage getMyDoctorApply();

    ResponseMessage getApplications();

    ResponseMessage approvedApplication(Long applicationId);

    ResponseMessage rejectedApplication(Long applicationId);

}
