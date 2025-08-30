package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.VisitTypeController;
import com.example.hospitalqueuesystemv2.dto.VisitTypeAdd;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.VisitTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class VisitTypeControllerImpl implements VisitTypeController {

    private final VisitTypeService visitTypeService;

    @Override
    public ResponseEntity<?> getAllVisitTypes() {
        ResponseMessage responseMessage = visitTypeService.getAllVisitTypes();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> addVisitType(VisitTypeAdd visitTypeAdd) {
        ResponseMessage responseMessage = visitTypeService.addVisitType(visitTypeAdd);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }


    @Override
    public ResponseEntity<?> getMyVisitTypes() {
        ResponseMessage responseMessage = visitTypeService.getMyVisitTypes();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
