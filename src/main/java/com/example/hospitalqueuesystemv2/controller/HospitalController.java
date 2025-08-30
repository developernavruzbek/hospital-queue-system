package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.HospitalAddDTO;
import com.example.hospitalqueuesystemv2.entity.Hospital;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/hospital")
public interface HospitalController {

    @GetMapping("/all-hospitals")
    ResponseEntity<?> getAllHospitals();

    @PostMapping("/create-hospital")
    ResponseEntity<?> createHospital(@RequestBody HospitalAddDTO hospitalAddDTO);

    @PutMapping("/update-hospital")
    ResponseEntity<?> updateHospital(@RequestParam Long hospitalID, @RequestBody HospitalAddDTO hospitalAddDTO);

    @DeleteMapping("/remove-hospital")
    ResponseEntity<?> removeHospital(@RequestParam Long hospitalID);

    @GetMapping("/get-hospital")
    ResponseEntity<?> getHospital(@RequestParam Long hospitalID);

    @GetMapping("/doctors/{id}")
    ResponseEntity<?> getDoctors(@PathVariable("id") Long id);


}
