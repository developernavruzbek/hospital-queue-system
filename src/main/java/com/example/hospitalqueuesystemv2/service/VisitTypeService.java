package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.VisitTypeAdd;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.stereotype.Service;

@Service
public interface VisitTypeService {

    ResponseMessage getAllVisitTypes();


    ResponseMessage addVisitType( VisitTypeAdd visitTypeAdd);


    ResponseMessage getMyVisitTypes();
}
