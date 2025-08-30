package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.OffDayRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/schedule-exception")
public interface ScheduleExceptionController {

    @PostMapping("/off-day")
    ResponseEntity<?> addOffDay(@RequestBody OffDayRequestDTO offDayRequestDTO);

    @GetMapping("/{id}")
    ResponseEntity<?> getAllOfDay(@PathVariable("id") Long id);

}
