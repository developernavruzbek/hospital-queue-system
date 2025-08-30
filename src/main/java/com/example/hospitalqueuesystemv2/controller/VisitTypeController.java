package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.VisitTypeAdd;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/visit-type")
public interface VisitTypeController {

    @GetMapping()
    ResponseEntity<?> getAllVisitTypes();


    @PostMapping()
    ResponseEntity<?> addVisitType(@RequestBody VisitTypeAdd visitTypeAdd);


    @GetMapping("/my-visit-types")
    ResponseEntity<?> getMyVisitTypes();
}
