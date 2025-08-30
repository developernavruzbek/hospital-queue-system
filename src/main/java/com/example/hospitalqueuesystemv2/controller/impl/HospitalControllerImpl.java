package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.HospitalController;
import com.example.hospitalqueuesystemv2.dto.HospitalAddDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HospitalControllerImpl implements HospitalController {
    private final HospitalService hospitalService;

    @Override
    public ResponseEntity<?> getAllHospitals() {
        ResponseMessage allHospitals = hospitalService.getAllHospitals();
        return ResponseEntity.status(allHospitals.getSuccess()?200:400).body(allHospitals);
    }

    @Override
    public ResponseEntity<?> createHospital(HospitalAddDTO hospitalAddDTO) {
        ResponseMessage hospital = hospitalService.createHospital(hospitalAddDTO);
        return ResponseEntity.status(hospital.getSuccess()?200:400).body(hospital);
    }

    @Override
    public ResponseEntity<?> updateHospital(Long hospitalID, HospitalAddDTO hospitalAddDTO) {
        ResponseMessage responseMessage = hospitalService.updateHospital(hospitalID, hospitalAddDTO);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> removeHospital(Long hospitalID) {
        ResponseMessage responseMessage = hospitalService.removeHospital(hospitalID);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getHospital(Long hospitalID) {
        ResponseMessage hospital = hospitalService.getHospital(hospitalID);
        return ResponseEntity.status(hospital.getSuccess()?200:400).body(hospital);
    }

    @Override
    public ResponseEntity<?> getDoctors(Long id) {
        ResponseMessage doctors = hospitalService.getDoctors(id);
        return ResponseEntity.status(doctors.getSuccess()?200:400).body(doctors);
    }
}
