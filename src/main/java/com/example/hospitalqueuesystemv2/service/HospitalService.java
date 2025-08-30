package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.HospitalAddDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
public interface HospitalService {

    ResponseMessage getAllHospitals();

    ResponseMessage createHospital( HospitalAddDTO hospitalAddDTO);

    ResponseMessage updateHospital( Long hospitalID,  HospitalAddDTO hospitalAddDTO);

    ResponseMessage removeHospital( Long hospitalID);

    ResponseMessage getHospital( Long hospitalID);

    ResponseMessage getDoctors( Long id);

}
