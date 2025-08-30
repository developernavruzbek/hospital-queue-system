package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.VisitTypeAdd;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.VisitTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitTypeServiceImpl implements VisitTypeService {
    private final UserRepository userRepository;

    @Override
    public ResponseMessage getAllVisitTypes() {
        List<VisitType> list = new ArrayList<>();
        list.add(VisitType.CONSULTATION);
        list.add(VisitType.CHECKUP);
        list.add(VisitType.SURGERY);
        return ResponseMessage.builder().success(true).message("All Visit Types ").data(list).build();
    }

    @Override
    public ResponseMessage addVisitType(VisitTypeAdd visitTypeAdd) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        try {

            VisitType visitType = VisitType.valueOf(visitTypeAdd.getVisitTypeName().toUpperCase());

            List<VisitType> allowedVisitTypes = user.getAllowedVisitTypes();
            if (allowedVisitTypes.contains(visitType)) {
                return ResponseMessage.builder()
                        .success(false)
                        .message("Visit Type Already Exists")
                        .data(null)
                        .build();
            }


            allowedVisitTypes.add(visitType);
            userRepository.save(user);

            return ResponseMessage.builder()
                    .success(true)
                    .message("Visit Type Added Successfully")
                    .data(visitType)
                    .build();

        } catch (IllegalArgumentException e) {

            return ResponseMessage.builder()
                    .success(false)
                    .message("Invalid Visit Type: " + visitTypeAdd.getVisitTypeName())
                    .data(null)
                    .build();
        }
    }


    @Override
    public ResponseMessage getMyVisitTypes() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<VisitType> allowedVisitTypes = user.getAllowedVisitTypes();
        if(allowedVisitTypes.isEmpty()){
            return ResponseMessage.builder().success(false).message("No Visit Types").data(null).build();
        }
        return ResponseMessage.builder()
                .success(true).message("Your Visit Types Are Available...").data(allowedVisitTypes).build();
    }
}
