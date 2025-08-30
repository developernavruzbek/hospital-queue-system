package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.DoctorScheduleRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface DoctorScheduleService {

    ResponseMessage save(DoctorScheduleRequestDTO doctorScheduleRequestDTO);


    ResponseMessage getDoctorSchedule( Long doctorId);
}
