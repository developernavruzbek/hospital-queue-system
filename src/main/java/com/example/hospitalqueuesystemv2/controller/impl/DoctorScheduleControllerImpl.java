package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.DoctorScheduleController;
import com.example.hospitalqueuesystemv2.dto.DoctorScheduleRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.DoctorScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DoctorScheduleControllerImpl  implements DoctorScheduleController {
    private final DoctorScheduleService doctorScheduleService;
    @Override
    public ResponseEntity<?> save(DoctorScheduleRequestDTO doctorScheduleRequestDTO) {
        ResponseMessage save = doctorScheduleService.save(doctorScheduleRequestDTO);
        return ResponseEntity.status(save.getSuccess()?200:400).body(save);
    }

    @Override
    public ResponseEntity<?> getDoctorSchedule(Long doctorId) {
        ResponseMessage doctorSchedule = doctorScheduleService.getDoctorSchedule(doctorId);
        return ResponseEntity.status(doctorSchedule.getSuccess()?200:400).body(doctorSchedule);
    }
}
