package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.OffDayRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface ScheduleExceptionService {

    ResponseMessage addOffDay(OffDayRequestDTO offDayRequestDTO);

    ResponseMessage  getAllOfDay(Long id);

}
