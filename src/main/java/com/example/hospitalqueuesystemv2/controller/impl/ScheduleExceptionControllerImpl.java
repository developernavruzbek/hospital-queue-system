package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.ScheduleExceptionController;
import com.example.hospitalqueuesystemv2.dto.OffDayRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.ScheduleExceptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class ScheduleExceptionControllerImpl implements ScheduleExceptionController {
    private final ScheduleExceptionService scheduleExceptionService;
    @Override
    public ResponseEntity<?> addOffDay(OffDayRequestDTO offDayRequestDTO) {
        ResponseMessage responseMessage = scheduleExceptionService.addOffDay(offDayRequestDTO);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }


    @Override
    public ResponseEntity<?> getAllOfDay(Long id) {
        ResponseMessage responseMessage = scheduleExceptionService.getAllOfDay(id);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
